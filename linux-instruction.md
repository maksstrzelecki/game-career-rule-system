# Eclipse 2021-09 + JDK 11 + Drools 7.46.0.Final (Linux)

Instrukcja konfiguracji środowiska programistycznego Eclipse IDE na systemie Linux (Ubuntu / Debian).

## 1. Instalacja Eclipse 2021-09

Pobierz Eclipse z oficjalnego archiwum:

[https://archive.eclipse.org/technology/epp/downloads/release/2021-09/](https://archive.eclipse.org/technology/epp/downloads/release/2021-09/)

Wybierz wersję:

- Linux x86_64 – standardowe komputery 64-bitowe Intel / AMD.
- Linux AArch64 – komputery z procesorami ARM64, jeśli dostępna.

### 1.1. Pobranie przez Terminal

Dla Linux x86_64:

```bash
cd ~/Downloads

wget -O eclipse.tar.gz \
"https://archive.eclipse.org/technology/epp/downloads/release/2021-09/R/eclipse-java-2021-09-R-linux-gtk-x86_64.tar.gz"
```

Rozpakuj archiwum:

```bash
tar -xzf eclipse.tar.gz
```

Przenieś Eclipse do katalogu /opt:

```bash
sudo mv eclipse /opt/eclipse-2021-09
```

Uruchom Eclipse:

```bash
/opt/eclipse-2021-09/eclipse
```

## 2. Instalacja JDK 11

Zainstaluj OpenJDK 11:

```bash
sudo apt update
sudo apt install openjdk-11-jdk
```

Sprawdź instalację:

```bash
java -version
javac -version
```

W przypadku Ubuntu/Debian z architekturą x86_64 standardowa ścieżka JDK to:

```text
/usr/lib/jvm/java-11-openjdk-amd64
```

Możesz sprawdzić dostępne instalacje:

```bash
ls /usr/lib/jvm/
```

Jeśli dystrybucja nie udostępnia OpenJDK 11 w repozytoriach, należy zainstalować odpowiednią dystrybucję JDK 11, np. Eclipse Temurin 11.

### 2.1. Ustawienie JAVA_HOME

Dodaj zmienne środowiskowe:

```bash
echo 'export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64' >> ~/.bashrc
echo 'export PATH=$JAVA_HOME/bin:$PATH' >> ~/.bashrc

source ~/.bashrc
```

Sprawdź:

```bash
echo $JAVA_HOME
java -version
```

### 2.2. Dodanie JDK 11 do Eclipse

1. Uruchom Eclipse.
2. Wybierz Preferences.
3. Rozwiń Java → Installed JREs.
4. Kliknij Add... → Standard VM → Next.
5. W polu JRE home wskaż:

```text
/usr/lib/jvm/java-11-openjdk-amd64
```

6. Ustaw nazwę JRE: `JDK 11`.
7. Kliknij Finish.
8. Zaznacz JDK 11 jako domyślne.
9. Kliknij Apply and Close.

### 2.3. Ustawienie poziomu kompilatora

1. Otwórz Window → Preferences.
2. Przejdź do Java → Compiler.
3. Ustaw Compiler compliance level na `11`.
4. Kliknij Apply and Close.

## 3. Instalacja JBoss Drools Plugin 7.46.0.Final

1. W Eclipse wybierz Help → Install New Software.
2. Kliknij Add...
3. Wprowadź:

**Name:**

```text
JBoss Drools 7.46.0.Final
```

**Location:**

```text
https://download.jboss.org/drools/release/7.46.0.Final/org.drools.updatesite/
```

4. Kliknij Add.
5. Zaznacz dostępne komponenty Drools.
6. Kliknij Next.
7. Zaakceptuj warunki licencji.
8. Kliknij Finish.

### 3.1. Weryfikacja instalacji

Sprawdź:

Help → About Eclipse IDE → Installation Details → Installed Software.

Możesz również sprawdzić dostępność kreatorów:

File → New → Other → wyszukaj Drools.

Jeśli Eclipse nie zapyta o restart, zamknij aplikację i uruchom ponownie.

## 4. Instalacja Drools Runtime 7.46.0.Final

**Uwaga:** Drools Plugin i Drools Runtime to dwa osobne komponenty. Instalacja wtyczki nie zastępuje instalacji runtime.

### 4.1. Pobranie i rozpakowanie

W Terminalu wykonaj:

```bash
cd ~/Downloads

wget -O drools.zip \
"https://download.jboss.org/drools/release/7.46.0.Final/drools-distribution-7.46.0.Final.zip"
```

Rozpakuj archiwum:

```bash
unzip drools.zip
```

Po rozpakowaniu powinien powstać katalog:

```text
~/Downloads/drools-distribution-7.46.0.Final/
```

Wewnątrz znajduje się katalog `binaries`.

### 4.2. Dodanie Runtime do Eclipse

1. Otwórz Window → Preferences.
2. Przejdź do Drools → Installed Drools Runtimes.
3. Kliknij Add...
4. Wprowadź nazwę:

```text
Drools 7.46.0.Final
```

5. W polu Path wskaż katalog:

```text
/home/USER/Downloads/drools-distribution-7.46.0.Final/binaries
```

Zamiast USER wpisz swoją nazwę użytkownika Linux.

Możesz też użyć ścieżki:

```text
~/Downloads/drools-distribution-7.46.0.Final/binaries
```

6. Kliknij OK.
7. Zaznacz dodany runtime.
8. Kliknij Set as Default, jeśli opcja jest dostępna.
9. Kliknij Apply and Close.

## 5. Import istniejącego projektu do Eclipse

1. Wybierz File → Import.
2. Rozwiń General.
3. Wybierz Existing Projects into Workspace.
4. Kliknij Next.
5. Przy Select root directory kliknij Browse.
6. Wskaż katalog zawierający plik `.project`.
7. Zaznacz wykryty projekt.
8. Kliknij Finish.

Projekt powinien pojawić się w Project Explorer.

## 6. Uruchomienie aplikacji

W Project Explorer rozwiń strukturę projektu:

```text
YourProject
└── src
    └── pl
        └── expert
            └── Main.java
```

Aby uruchomić aplikację:

1. Kliknij prawym przyciskiem myszy na `Main.java`.
2. Wybierz Run As.
3. Wybierz Java Application.

Wynik działania programu będzie dostępny w zakładce Console.

## 7. Weryfikacja konfiguracji

Przed rozpoczęciem pracy upewnij się, że:

- [ ] Eclipse 2021-09 jest zainstalowany.
- [ ] JDK 11 jest zainstalowane i dodane do Eclipse.
- [ ] JAVA_HOME wskazuje na JDK 11.
- [ ] Compiler compliance level jest ustawiony na 11.
- [ ] JBoss Drools Plugin 7.46.0.Final jest zainstalowany.
- [ ] Eclipse zostało ponownie uruchomione.
- [ ] Drools Runtime 7.46.0.Final jest dodany.
- [ ] Drools Runtime jest ustawiony jako domyślny.
- [ ] Projekt został zaimportowany do Workspace.
- [ ] Main.java uruchamia się jako Java Application.

---

**Wersje środowiska:**

- IDE: Eclipse 2021-09
- Java: JDK 11
- Drools Plugin: 7.46.0.Final
- Drools Runtime: 7.46.0.Final
- System: Linux (Ubuntu / Debian)
- Architektura: x86_64
