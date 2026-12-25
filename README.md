# Java Programming Exercises Collection – Advanced

## Versione Italiana

### Progettazione Software – Esercizi di Programmazione in Java - Avanzati

### Descrizione

Questa repository raccoglie esercizi e progetti sviluppati in linguaggio **Java** durante il corso universitario di **Progettazione Software**. I progetti sono stati realizzati utilizzando l'ambiente di sviluppo **Eclipse** e sono organizzati in cartelle indipendenti, ciascuna corrispondente a un progetto Eclipse.

La raccolta documenta esercizi dedicati alla programmazione a oggetti e ad alcuni argomenti avanzati del linguaggio Java, tra cui ereditarietà, classi astratte, interfacce, generics, programmazione funzionale, interfacce grafiche, gestione degli eventi, programmazione concorrente e programmazione di rete.

### Informazioni sul corso

- **Università:** Università degli Studi di Brescia (UniBS)
- **Corso di laurea:** Ingegneria delle Tecnologie per l'Impresa Digitale
- **Insegnamento:** Progettazione Software
- **Anno accademico:** 2024/2025
- **Periodo:** Secondo anno – Primo semestre
- **Linguaggio:** Java
- **Ambiente di sviluppo:** Eclipse

### Struttura della repository

La repository contiene **26 progetti Java indipendenti**, ciascuno dedicato a uno specifico esercizio o argomento del corso:

```text
Java-Programming-Exercises-Advanced/
├── README.md
├── .gitignore
├── ES01_StringMagic/
├── ES02_BankAccountClassic/
├── ES03_BankAccountEreditary/
├── ES04_Square/
├── ES05_Fruits/
├── ES06_Printer/
├── ES07_Couple/
├── ES08_CoupleMixed/
├── ES09_CoupleOrdered/
├── ES10_BooksShop/
├── ES11_Factory/
├── ES12_Palindrom/
├── ES13_ComparateArrays/
├── ES14_Window/
├── ES15_BouncingBall/
├── ES16_PingPong/
├── ES17_Counting/
├── ES18_PostOffice/
├── ES19_CalculatorOldVersion/
├── ES20_CalculatorNewVersion/
├── ES21_NetworkInterface/
├── ES22_Resolve/
├── ES23_CountDown/
├── ES24_LambdaExpressionExample/
├── ES25_SimpleGUI/
└── ES26_SharedBufferSensors/
```

Ogni cartella `ESxx_NomeProgetto` contiene il relativo progetto Eclipse e il codice sorgente Java nella cartella `src`. I file di configurazione Eclipse e gli eventuali documenti di supporto sono mantenuti ove presenti.

### Elenco dei progetti

| N. | Progetto | Descrizione |
|---:|---|---|
| 01 | [StringMagic](ES01_StringMagic/README.md) | Operazioni e manipolazione delle stringhe in Java. |
| 02 | [BankAccountClassic](ES02_BankAccountClassic/README.md) | Modellazione di un conto bancario e gestione delle relative operazioni. |
| 03 | [BankAccountEreditary](ES03_BankAccountEreditary/README.md) | Modellazione dei conti bancari attraverso l'ereditarietà. |
| 04 | [Square](ES04_Square/README.md) | Modellazione di quadrati e utilizzo dell'ereditarietà per rappresentare figure geometriche. |
| 05 | [Fruits](ES05_Fruits/README.md) | Gerarchia di frutti e utilizzo dei generics. |
| 06 | [Printer](ES06_Printer/README.md) | Interfacce e stampanti generiche per rappresentare operazioni di stampa. |
| 07 | [Couple](ES07_Couple/README.md) | Coppia generica di elementi confrontabili. |
| 08 | [CoupleMixed](ES08_CoupleMixed/README.md) | Coppia generica contenente elementi di tipo differente. |
| 09 | [CoupleOrdered](ES09_CoupleOrdered/README.md) | Coppia generica ordinabile mediante confronto tra gli elementi. |
| 10 | [BooksShop](ES10_BooksShop/README.md) | Filtraggio e selezione di libri attraverso predicati ed espressioni lambda. |
| 11 | [Factory](ES11_Factory/README.md) | Modellazione di prodotti e carrello, con gestione generica degli sconti. |
| 12 | [Palindrom](ES12_Palindrom/README.md) | Verifica di parole o sequenze palindrome mediante espressioni lambda. |
| 13 | [ComparateArrays](ES13_ComparateArrays/README.md) | Confronto e ordinamento di array mediante `Comparator` ed espressioni lambda. |
| 14 | [Window](ES14_Window/README.md) | Realizzazione di una finestra grafica con Java Swing. |
| 15 | [BouncingBall](ES15_BouncingBall/README.md) | Animazione grafica di una palla rimbalzante. |
| 16 | [PingPong](ES16_PingPong/README.md) | Introduzione alla programmazione concorrente tramite thread che simulano un'interazione Ping-Pong. |
| 17 | [Counting](ES17_Counting/README.md) | Gestione di un contatore condiviso tra thread e utilizzo della sincronizzazione. |
| 18 | [PostOffice](ES18_PostOffice/README.md) | Modello produttore-consumatore attraverso un buffer condiviso. |
| 19 | [CalculatorOldVersion](ES19_CalculatorOldVersion/README.md) | Prima versione di una calcolatrice grafica. |
| 20 | [CalculatorNewVersion](ES20_CalculatorNewVersion/README.md) | Calcolatrice grafica con libreria esterna `exp4j` per valutare espressioni matematiche. |
| 21 | [NetworkInterface](ES21_NetworkInterface/README.md) | Esplorazione e gestione delle interfacce di rete disponibili nel sistema. |
| 22 | [Resolve](ES22_Resolve/README.md) | Risoluzione concorrente di hostname attraverso thread e funzionalità di rete. |
| 23 | [CountDown](ES23_CountDown/README.md) | Applicazione client-server TCP: il client invia il valore iniziale 100 e il server restituisce il conto alla rovescia fino a zero, gestendo ogni connessione tramite un thread dedicato. |
| 24 | [LambdaExpressionExample](ES24_LambdaExpressionExample/README.md) | Interfaccia funzionale generica, espressioni lambda e trasformazione degli elementi di un array di stringhe. |
| 25 | [SimpleGUI](ES25_SimpleGUI/README.md) | Interfaccia grafica Swing con campo di testo, pulsante, etichetta e gestione degli eventi. |
| 26 | [SharedBufferSensors](ES26_SharedBufferSensors/README.md) | Cinque thread sensore generano valori casuali e li inseriscono in un buffer condiviso protetto da sincronizzazione. |

### Argomenti principali

- **Programmazione a oggetti:** classi, oggetti, incapsulamento, ereditarietà, polimorfismo e classi astratte.
- **Generics e interfacce:** parametri di tipo, vincoli sui tipi, `Comparable`, `Comparator` e interfacce generiche.
- **Programmazione funzionale:** interfacce funzionali, predicati ed espressioni lambda.
- **Interfacce grafiche:** Java Swing, componenti GUI e gestione degli eventi.
- **Programmazione concorrente:** thread, sincronizzazione, risorse condivise, `wait()`, `notifyAll()`, executor e future.
- **Programmazione di rete:** interfacce di rete, indirizzi IP, risoluzione degli hostname e comunicazione client-server tramite TCP.

### Tecnologie e strumenti

- **Java** – linguaggio utilizzato per lo sviluppo degli esercizi.
- **Java SE 17** – versione configurata nei progetti Eclipse.
- **Eclipse IDE** – ambiente di sviluppo e gestione dei progetti.
- **Java Swing** – libreria utilizzata per le interfacce grafiche.
- **JUnit 5** – framework di test, ove previsto dai singoli progetti.
- **exp4j** – libreria esterna utilizzata da `ES20_CalculatorNewVersion` per la valutazione delle espressioni matematiche.

### Importazione dei progetti in Eclipse

1. Clonare o scaricare la repository sul computer.
2. Avviare Eclipse e selezionare il workspace desiderato.
3. Aprire **File → Import… → General → Existing Projects into Workspace**.
4. Selezionare come directory principale la cartella della repository.
5. Selezionare i progetti individuati che si desidera importare.
6. Confermare con **Finish** e attendere la compilazione automatica.

Ogni esercizio è un progetto Eclipse indipendente e può essere importato e gestito separatamente.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con Java SE 17.
2. Controllare le eventuali dipendenze esterne richieste dal progetto.
3. Aprire la classe principale o la classe di avvio dell'esercizio.
4. Selezionare **Run As → Java Application**.

Per i progetti che prevedono test, utilizzare **Run As → JUnit Test**, ove applicabile.

### Dipendenze esterne e note

- La maggior parte degli esercizi utilizza esclusivamente le API standard di Java.
- `ES20_CalculatorNewVersion` utilizza la libreria esterna **exp4j**. Il JAR non è incluso nell'archivio di origine e deve essere aggiunto al Build Path di Eclipse. Il file `.classpath` originale contiene inoltre un percorso assoluto locale che deve essere aggiornato.
- `ES23_CountDown` contiene sorgenti client-server incompleti e non compilabili nella forma ricevuta; il codice deve essere completato prima dell'esecuzione.
- `ES24_LambdaExpressionExample`, `ES25_SimpleGUI` ed `ES26_SharedBufferSensors` includono i rispettivi sorgenti e file di configurazione Eclipse.

### Documentazione e file inclusi

- I sorgenti Java e i file di configurazione Eclipse sono mantenuti nei rispettivi progetti.
- Le cartelle `bin` e i file `.class` compilati possono essere rigenerati da Eclipse durante la compilazione.
- Le librerie esterne e i documenti di supporto sono mantenuti ove presenti nell'archivio.
- Le impostazioni `.settings` sono mantenute ove presenti.
- La cartella `.metadata` del workspace Eclipse non fa parte della repository.

### Note

La documentazione descrive il comportamento ricavato dai sorgenti e dai file inclusi nella repository. I progetti rimangono indipendenti e non sono stati fusi in un'unica applicazione.

---

## English Version

### Software Design – Java Programming Exercises - Advanced

### Description

This repository contains exercises and projects developed in **Java** as part of the university course **Software Design**. The projects were created using the **Eclipse** development environment and are organized into independent folders, each corresponding to an Eclipse project.

The collection covers object-oriented programming and selected advanced Java topics, including inheritance, abstract classes, interfaces, generics, functional programming, graphical user interfaces, event handling, concurrent programming and network programming.

### Course information

- **University:** University of Brescia (UniBS)
- **Degree programme:** Digital Business Technologies Engineering
- **Course:** Software Design
- **Academic year:** 2024/2025
- **Period:** Second year – First semester
- **Language:** Java
- **Development environment:** Eclipse

### Repository structure

The repository contains **26 independent Java projects**, each dedicated to a specific exercise or course topic:

```text
Java-Programming-Exercises-Advanced/
├── README.md
├── .gitignore
├── ES01_StringMagic/
├── ES02_BankAccountClassic/
├── ES03_BankAccountEreditary/
├── ES04_Square/
├── ES05_Fruits/
├── ES06_Printer/
├── ES07_Couple/
├── ES08_CoupleMixed/
├── ES09_CoupleOrdered/
├── ES10_BooksShop/
├── ES11_Factory/
├── ES12_Palindrom/
├── ES13_ComparateArrays/
├── ES14_Window/
├── ES15_BouncingBall/
├── ES16_PingPong/
├── ES17_Counting/
├── ES18_PostOffice/
├── ES19_CalculatorOldVersion/
├── ES20_CalculatorNewVersion/
├── ES21_NetworkInterface/
├── ES22_Resolve/
├── ES23_CountDown/
├── ES24_LambdaExpressionExample/
├── ES25_SimpleGUI/
└── ES26_SharedBufferSensors/
```

Each `ESxx_ProjectName` folder contains its Eclipse project and Java source code in the `src` folder. Eclipse configuration files and supporting documents are retained where available.

### Project list

| No. | Project | Description |
|---:|---|---|
| 01 | [StringMagic](ES01_StringMagic/README.md) | String operations and manipulation in Java. |
| 02 | [BankAccountClassic](ES02_BankAccountClassic/README.md) | Modelling a bank account and managing its operations. |
| 03 | [BankAccountEreditary](ES03_BankAccountEreditary/README.md) | Bank account modelling using inheritance. |
| 04 | [Square](ES04_Square/README.md) | Modelling squares and using inheritance to represent geometric shapes. |
| 05 | [Fruits](ES05_Fruits/README.md) | A fruit hierarchy and the use of generics. |
| 06 | [Printer](ES06_Printer/README.md) | Interfaces and generic printers for representing printing operations. |
| 07 | [Couple](ES07_Couple/README.md) | A generic pair of comparable elements. |
| 08 | [CoupleMixed](ES08_CoupleMixed/README.md) | A generic pair containing elements of different types. |
| 09 | [CoupleOrdered](ES09_CoupleOrdered/README.md) | An orderable generic pair using comparisons between its elements. |
| 10 | [BooksShop](ES10_BooksShop/README.md) | Filtering and selecting books using predicates and lambda expressions. |
| 11 | [Factory](ES11_Factory/README.md) | Product and shopping cart modelling, with generic discount management. |
| 12 | [Palindrom](ES12_Palindrom/README.md) | Checking words or sequences for palindromes using lambda expressions. |
| 13 | [ComparateArrays](ES13_ComparateArrays/README.md) | Comparing and sorting arrays using `Comparator` and lambda expressions. |
| 14 | [Window](ES14_Window/README.md) | Creating a graphical window using Java Swing. |
| 15 | [BouncingBall](ES15_BouncingBall/README.md) | A graphical bouncing ball animation. |
| 16 | [PingPong](ES16_PingPong/README.md) | Introduction to concurrency through threads simulating a Ping-Pong interaction. |
| 17 | [Counting](ES17_Counting/README.md) | Managing a shared counter between threads and using synchronization. |
| 18 | [PostOffice](ES18_PostOffice/README.md) | The producer-consumer model using a shared buffer. |
| 19 | [CalculatorOldVersion](ES19_CalculatorOldVersion/README.md) | An initial version of a graphical calculator. |
| 20 | [CalculatorNewVersion](ES20_CalculatorNewVersion/README.md) | A graphical calculator using the external `exp4j` library to evaluate mathematical expressions. |
| 21 | [NetworkInterface](ES21_NetworkInterface/README.md) | Exploring and managing the network interfaces available on the system. |
| 22 | [Resolve](ES22_Resolve/README.md) | Concurrent hostname resolution using threads and networking features. |
| 23 | [CountDown](ES23_CountDown/README.md) | TCP client-server application: the client sends the initial value 100 and the server returns the countdown down to zero, managing each connection through a dedicated thread. |
| 24 | [LambdaExpressionExample](ES24_LambdaExpressionExample/README.md) | A generic functional interface, lambda expressions and transformation of string array elements. |
| 25 | [SimpleGUI](ES25_SimpleGUI/README.md) | A Swing graphical interface with a text field, button, label and event handling. |
| 26 | [SharedBufferSensors](ES26_SharedBufferSensors/README.md) | Five sensor threads generate random values and add them to a synchronized shared buffer. |

### Main topics

- **Object-oriented programming:** classes, objects, encapsulation, inheritance, polymorphism and abstract classes.
- **Generics and interfaces:** type parameters, bounded types, `Comparable`, `Comparator` and generic interfaces.
- **Functional programming:** functional interfaces, predicates and lambda expressions.
- **Graphical user interfaces:** Java Swing, GUI components and event handling.
- **Concurrent programming:** threads, synchronization, shared resources, `wait()`, `notifyAll()`, executors and futures.
- **Network programming:** network interfaces, IP addresses, hostname resolution and TCP client-server communication.

### Technologies and tools

- **Java** – programming language used to develop the exercises.
- **Java SE 17** – version configured in the Eclipse projects.
- **Eclipse IDE** – development environment and project management.
- **Java Swing** – library used to create graphical user interfaces.
- **JUnit 5** – testing framework, where required by individual projects.
- **exp4j** – external library used by `ES20_CalculatorNewVersion` to evaluate mathematical expressions.

### Importing the projects into Eclipse

1. Clone or download the repository to your computer.
2. Start Eclipse and select the desired workspace.
3. Open **File → Import… → General → Existing Projects into Workspace**.
4. Select the repository folder as the root directory.
5. Select the detected projects you want to import.
6. Click **Finish** and wait for Eclipse to build the projects.

Each exercise is an independent Eclipse project and can be imported and managed separately.

### Building and running

1. Make sure a JDK compatible with Java SE 17 is configured.
2. Check any external dependencies required by the project.
3. Open the main class or entry-point class of the selected exercise.
4. Select **Run As → Java Application**.

For projects that include tests, use **Run As → JUnit Test**, where applicable.

### External dependencies and notes

- Most exercises use only the standard Java APIs.
- `ES20_CalculatorNewVersion` uses the external **exp4j** library. The JAR file is not included in the original archive and must be added to the Eclipse Build Path. The original `.classpath` file also contains a local absolute path that must be updated.
- `ES23_CountDown` contains incomplete client-server source files that do not compile as supplied; the code must be completed before it can be run.
- `ES24_LambdaExpressionExample`, `ES25_SimpleGUI` and `ES26_SharedBufferSensors` include their source files and Eclipse configuration files.

### Documentation and included files

- Java source files and Eclipse project configuration files are retained in their respective projects.
- The `bin` folders and compiled `.class` files can be regenerated by Eclipse during compilation.
- External libraries and supporting documents are retained where available in the archive.
- Existing `.settings` folders are retained where available.
- The Eclipse workspace `.metadata` folder is not part of this repository.

### Notes

This documentation describes behaviour derived from the source code and files included in the repository. The projects remain independent and have not been merged into a single application.
