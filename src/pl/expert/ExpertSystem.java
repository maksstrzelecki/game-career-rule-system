package pl.expert;

import java.util.List;
import org.kie.api.KieServices;
import org.kie.api.KieBase;
import org.kie.api.definition.type.FactType;
import org.kie.api.runtime.KieSession;

final class ExpertSystem implements AutoCloseable {
    private final KieBase base;
    private KieSession session;
    private final FactType question, answer, recommendation;

    ExpertSystem() {
        base = KieServices.Factory.get().getKieClasspathContainer().getKieBase();
        question = base.getFactType("pl.expert.knowledge", "Question");
        answer = base.getFactType("pl.expert.knowledge", "Answer");
        recommendation = base.getFactType("pl.expert.knowledge", "Recommendation");
        restart();
    }

    void restart() {
        close();
        session = base.newKieSession();
        session.fireAllRules();
    }

    private Object find(FactType type) {
        var matches = session.getObjects(type.getFactClass()::isInstance);
        if (matches.size() > 1) throw new IllegalStateException(type.getName());
        return matches.stream().findFirst().orElse(null);
    }

    String key() {
        Object current = find(question);
        Object result = find(recommendation);
        if ((current == null) == (result == null)) {
            throw new IllegalStateException("Oczekiwano jednego pytania lub wyniku");
        }
        return current == null ? (String) recommendation.get(result, "role")
                               : (String) question.get(current, "topic");
    }

    List<?> options() {
        Object current = find(question);
        return current == null ? List.of() : (List<?>) question.get(current, "options");
    }

    void choose(Object option) {
        Object current = find(question);
        if (!options().contains(option)) throw new IllegalArgumentException();
        try {
            Object fact = answer.newInstance();
            answer.set(fact, "topic", question.get(current, "topic"));
            answer.set(fact, "choice", option);
            session.delete(session.getFactHandle(current));
            session.insert(fact);
            session.fireAllRules();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    public void close() {
        if (session != null) session.dispose();
    }
}
