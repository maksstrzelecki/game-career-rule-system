# Kariera w branży gier

System ekspercki oparty na grafice
z pliku GameDesignServicesChoose.decision-flowchart.jpg

## Uruchomienie w Eclipse

1. W Eclipse 2021-09 wybierz JDK 11 w Preferences → Java → Installed JREs.
   Ustaw poziom kompilatora na 11.
2. Jeśli brakuje wtyczki JBoss Drools 7.46.0.Final, użyj Help → Install New Software
   i [repozytorium wtyczki](https://download.jboss.org/drools/release/7.46.0.Final/org.drools.updatesite/).
3. Rozpakuj [Drools Runtime 7.46.0.Final](https://download.jboss.org/drools/release/7.46.0.Final/drools-distribution-7.46.0.Final.zip).
   W Preferences → Drools → Installed Drools Runtimes dodaj folder binaries
   i oznacz ten runtime jako domyślny.
4. Wybierz File → Import → General → Existing Projects into Workspace.
   Wskaż katalog zawierający plik .project.
5. Uruchom src/pl/expert/Main.java przez Run As → Java Application.

Jeżeli Eclipse nie rozpozna kontenera Drools, w Java Build Path → Libraries
usuń nierozpoznany wpis i przez Add External JARs dodaj wszystkie pliki JAR
z binaries do Classpath

