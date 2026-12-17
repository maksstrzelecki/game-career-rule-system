package pl.expert;

import java.util.*;

public class PathsTest {
    private static final ResourceBundle texts = ResourceBundle.getBundle("messages");
    private static final Set<String> questions = new HashSet<>();
    private static final Set<String> results = new HashSet<>();
    private static int paths;
    // Wyniki w kolejności przejścia gałęzi grafiki od pierwszej opcji do ostatniej.
    private static final String[] EXPECTED = new Scanner(
        PathsTest.class.getResourceAsStream("/expected.txt"), "UTF-8").tokens().toArray(String[]::new);

    public static void main(String[] args) {
        try (ExpertSystem system = new ExpertSystem()) {
            visit(system, new ArrayList<>());
        }
        System.out.printf("%d questions, %d results, %d paths%n", questions.size(), results.size(), paths);
        if (paths != EXPECTED.length || questions.size() != 39 || results.size() != 41) throw new AssertionError();
    }

    private static void visit(ExpertSystem system, List<Object> history) {
        system.restart();
        for (Object choice : history) system.choose(choice);
        String key = system.key();
        texts.getString(key);
        if (system.options().isEmpty()) {
            if (!key.equals(EXPECTED[paths])) {
                throw new AssertionError(history + " -> " + key + ", expected " + EXPECTED[paths]);
            }
            results.add(key);
            paths++;
            return;
        }
        questions.add(key);
        if (history.size() >= 39) throw new AssertionError(key);
        for (Object choice : system.options()) {
            texts.getString(choice.toString());
            history.add(choice);
            visit(system, history);
            history.remove(history.size() - 1);
        }
    }
}
