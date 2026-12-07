# Java Programming Exercises – Advanced

## Versione Italiana

### Progettazione Software - linguaggio Java

### Descrizione

Questa repository raccoglie esercizi e progetti sviluppati in linguaggio **Java** durante il corso universitario di **Progettazione Software**. I progetti sono stati realizzati utilizzando l'ambiente di sviluppo **Eclipse** e sono organizzati in cartelle indipendenti, ciascuna corrispondente a un progetto Eclipse.

La raccolta documenta esercizi dedicati alla progettazione a oggetti e ad alcuni argomenti avanzati del linguaggio Java, tra cui ereditarietà, classi astratte, interfacce, generics, programmazione funzionale, interfacce grafiche, gestione degli eventi, programmazione concorrente e programmazione di rete.

### Informazioni sul corso

- **Università:** Università degli Studi di Brescia (UniBS)
- **Corso di laurea:** Ingegneria delle Tecnologie per l'Impresa Digitale
- **Insegnamento:** Progettazione Software
- **Anno accademico:** 2024/2025
- **Periodo:** Secondo anno - Primo semestre
- **Linguaggio:** Java
- **Ambiente di sviluppo:** Eclipse

### Struttura della repository

La repository contiene 23 progetti Java indipendenti, ciascuno dedicato a uno specifico esercizio o argomento del corso:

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
└── ES23_CountDown/
```

Ogni cartella `ESxx_NomeProgetto` contiene il relativo progetto Eclipse, il codice sorgente Java nella cartella `src` e un README dedicato. Dove presenti, sono stati mantenuti anche i file di configurazione Eclipse, le librerie e i documenti di supporto.

### Elenco dei progetti

| N. | Progetto | Descrizione |
|---:|---|---|
| 01 | [StringMagic](ES01_StringMagic/README.md) | Esercizio dedicato alle operazioni e alla manipolazione delle stringhe in Java. |
| 02 | [BankAccountClassic](ES02_BankAccountClassic/README.md) | Modellazione di un conto bancario attraverso una classe, con gestione delle relative operazioni. |
| 03 | [BankAccountEreditary](ES03_BankAccountEreditary/README.md) | Evoluzione della modellazione dei conti bancari attraverso l'utilizzo dell'ereditarietà. |
| 04 | [Square](ES04_Square/README.md) | Modellazione di quadrati e utilizzo dell'ereditarietà nella rappresentazione delle figure. |
| 05 | [Fruits](ES05_Fruits/README.md) | Definizione di una gerarchia di frutti e utilizzo dei generics. |
| 06 | [Printer](ES06_Printer/README.md) | Utilizzo di interfacce e stampanti generiche per rappresentare operazioni di stampa. |
| 07 | [Couple](ES07_Couple/README.md) | Realizzazione di una coppia generica di elementi confrontabili. |
| 08 | [CoupleMixed](ES08_CoupleMixed/README.md) | Realizzazione di una coppia generica che può contenere elementi di tipo differente. |
| 09 | [CoupleOrdered](ES09_CoupleOrdered/README.md) | Realizzazione di una coppia generica ordinabile attraverso il confronto tra gli elementi. |
| 10 | [BooksShop](ES10_BooksShop/README.md) | Filtraggio e selezione di libri attraverso predicati e funzioni lambda. |
| 11 | [Factory](ES11_Factory/README.md) | Modellazione di prodotti e carrello, con gestione generica degli sconti. |
| 12 | [Palindrom](ES12_Palindrom/README.md) | Verifica di parole o sequenze palindrome attraverso l'utilizzo di espressioni lambda. |
| 13 | [ComparateArrays](ES13_ComparateArrays/README.md) | Confronto e ordinamento di array mediante `Comparator` ed espressioni lambda. |
| 14 | [Window](ES14_Window/README.md) | Realizzazione di una finestra grafica utilizzando Java Swing. |
| 15 | [BouncingBall](ES15_BouncingBall/README.md) | Realizzazione di un'animazione grafica di una palla rimbalzante. |
| 16 | [PingPong](ES16_PingPong/README.md) | Introduzione alla programmazione concorrente attraverso thread che simulano un'interazione Ping-Pong. |
| 17 | [Counting](ES17_Counting/README.md) | Gestione di un contatore condiviso tra thread e utilizzo della sincronizzazione. |
| 18 | [PostOffice](ES18_PostOffice/README.md) | Implementazione del modello produttore-consumatore attraverso un buffer condiviso. |
| 19 | [CalculatorOldVersion](ES19_CalculatorOldVersion/README.md) | Realizzazione di una calcolatrice grafica attraverso una prima versione dell'applicazione. |
| 20 | [CalculatorNewVersion](ES20_CalculatorNewVersion/README.md) | Evoluzione della calcolatrice grafica, con utilizzo della libreria esterna `exp4j` per la valutazione delle espressioni matematiche. |
| 21 | [NetworkInterface](ES21_NetworkInterface/README.md) | Esplorazione e gestione delle interfacce di rete disponibili nel sistema. |
| 22 | [Resolve](ES22_Resolve/README.md) | Risoluzione concorrente di hostname attraverso thread e funzionalità di rete. |
| 23 | [CountDown](ES23_CountDown/README.md) | Esercizio introduttivo alla comunicazione client-server tramite TCP e alla gestione di un countdown. I sorgenti ricevuti risultano incompleti. |

### Argomenti principali

La raccolta affronta diversi argomenti relativi alla progettazione e allo sviluppo di applicazioni Java:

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
- **Java Swing** – libreria utilizzata per la realizzazione delle interfacce grafiche.
- **JUnit 5** – framework di test, ove previsto dai singoli progetti.
- **exp4j** – libreria esterna utilizzata dal progetto `ES20_CalculatorNewVersion` per la valutazione delle espressioni matematiche.

### Importazione dei progetti in Eclipse

1. Clonare o scaricare la repository sul computer.
2. Avviare Eclipse e selezionare il workspace desiderato.
3. Aprire **File → Import… → General → Existing Projects into Workspace**.
4. Selezionare come directory principale la cartella della repository.
5. Nell'elenco dei progetti individuati, selezionare i progetti che si desidera importare.
6. Confermare con **Finish** e attendere la compilazione automatica.

Ogni esercizio è un progetto Eclipse indipendente e può essere importato e gestito separatamente dagli altri.

### Compilazione ed esecuzione

I progetti sono configurati come progetti Java Eclipse. Dopo l'importazione:

1. Verificare che sia configurato un JDK compatibile con Java SE 17.
2. Controllare le eventuali dipendenze esterne richieste dal progetto.
3. Aprire la classe principale o la classe di avvio dell'esercizio desiderato.
4. Selezionare **Run As → Java Application**.

Per i progetti che prevedono test, verificare la configurazione delle relative librerie e utilizzare **Run As → JUnit Test**, ove applicabile.

### Dipendenze esterne e note

- La maggior parte degli esercizi utilizza esclusivamente le API standard di Java.
- Il progetto `ES20_CalculatorNewVersion` utilizza la libreria esterna **exp4j**. Il file JAR non è incluso nell'archivio ricevuto e deve essere aggiunto al Build Path di Eclipse. Il file `.classpath` originale contiene inoltre un percorso assoluto locale che deve essere aggiornato.
- Il progetto `ES23_CountDown` contiene sorgenti client-server incompleti e non compilabili nella forma ricevuta. La documentazione descrive l'obiettivo apparente dell'esercizio, ma il codice deve essere completato prima dell'esecuzione.

### Documentazione e file inclusi

- I sorgenti Java e i file di configurazione Eclipse sono mantenuti nei rispettivi progetti.
- Le cartelle `bin` e i file `.class` compilati non sono inclusi, poiché vengono rigenerati da Eclipse durante la compilazione.
- Le librerie esterne eventualmente presenti nei progetti sono mantenute, ove incluse nell'archivio originale.
- I documenti e i file di supporto presenti nei singoli progetti sono conservati.
- Le impostazioni `.settings` sono mantenute ove presenti.
- La cartella `.metadata` del workspace Eclipse non fa parte della repository.

### Note

I README descrivono il comportamento ricavato dai sorgenti e dai file inclusi nell'archivio ricevuto. I progetti sono mantenuti separati e non sono stati fusi in un'unica applicazione.

---

## English Version

### Software Design - Java Language

### Description

This repository collects exercises and projects developed in **Java** as part of the university course **Software Design**. The projects were created using the **Eclipse** development environment and are organized into independent folders, each corresponding to an Eclipse project.

The collection covers object-oriented design and selected advanced Java topics, including inheritance, abstract classes, interfaces, generics, functional programming, graphical user interfaces, event handling, concurrent programming and network programming.

### Course information

- **University:** University of Brescia (UniBS)
- **Degree programme:** Digital Business Technologies Engineering
- **Course:** Software Design
- **Academic year:** 2024/2025
- **Period:** Second year - First semester
- **Language:** Java
- **Development environment:** Eclipse

### Repository structure

The repository contains 23 independent Java projects, each dedicated to a specific exercise or topic covered during the course:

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
└── ES23_CountDown/
```

Each `ESxx_ProjectName` folder contains its corresponding Eclipse project, Java source code in the `src` folder and a dedicated README. Eclipse configuration files, libraries and supporting documents have also been retained where available.

### Project list

| No. | Project | Description |
|---:|---|---|
| 01 | [StringMagic](ES01_StringMagic/README.md) | Exercise focused on string operations and manipulation in Java. |
| 02 | [BankAccountClassic](ES02_BankAccountClassic/README.md) | Modelling a bank account through a class and managing its related operations. |
| 03 | [BankAccountEreditary](ES03_BankAccountEreditary/README.md) | Extension of bank account modelling through inheritance. |
| 04 | [Square](ES04_Square/README.md) | Modelling squares and using inheritance to represent geometric shapes. |
| 05 | [Fruits](ES05_Fruits/README.md) | Definition of a fruit hierarchy and use of generics. |
| 06 | [Printer](ES06_Printer/README.md) | Use of interfaces and generic printers to represent printing operations. |
| 07 | [Couple](ES07_Couple/README.md) | Implementation of a generic pair of comparable elements. |
| 08 | [CoupleMixed](ES08_CoupleMixed/README.md) | Implementation of a generic pair that can contain elements of different types. |
| 09 | [CoupleOrdered](ES09_CoupleOrdered/README.md) | Implementation of an orderable generic pair using comparisons between its elements. |
| 10 | [BooksShop](ES10_BooksShop/README.md) | Filtering and selecting books using predicates and lambda expressions. |
| 11 | [Factory](ES11_Factory/README.md) | Modelling products and a shopping cart, with generic discount management. |
| 12 | [Palindrom](ES12_Palindrom/README.md) | Checking words or sequences for palindromes using lambda expressions. |
| 13 | [ComparateArrays](ES13_ComparateArrays/README.md) | Comparing and sorting arrays using `Comparator` and lambda expressions. |
| 14 | [Window](ES14_Window/README.md) | Creating a graphical window using Java Swing. |
| 15 | [BouncingBall](ES15_BouncingBall/README.md) | Implementing a graphical bouncing ball animation. |
| 16 | [PingPong](ES16_PingPong/README.md) | Introduction to concurrent programming through threads simulating a Ping-Pong interaction. |
| 17 | [Counting](ES17_Counting/README.md) | Managing a shared counter between threads and using synchronization. |
| 18 | [PostOffice](ES18_PostOffice/README.md) | Implementing the producer-consumer model through a shared buffer. |
| 19 | [CalculatorOldVersion](ES19_CalculatorOldVersion/README.md) | Implementation of a graphical calculator in its initial version. |
| 20 | [CalculatorNewVersion](ES20_CalculatorNewVersion/README.md) | Enhanced version of the graphical calculator, using the external `exp4j` library to evaluate mathematical expressions. |
| 21 | [NetworkInterface](ES21_NetworkInterface/README.md) | Exploring and managing the network interfaces available on the system. |
| 22 | [Resolve](ES22_Resolve/README.md) | Concurrent hostname resolution using threads and networking features. |
| 23 | [CountDown](ES23_CountDown/README.md) | Introductory exercise on TCP client-server communication and countdown management. The supplied source files are incomplete. |

### Main topics

The collection covers several topics related to Java application design and development:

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
5. Select the projects you want to import from the detected-project list.
6. Click **Finish** and wait for Eclipse to build the projects.

Each exercise is an independent Eclipse project and can be imported and managed separately.

### Building and running

The projects are configured as Eclipse Java projects. After importing:

1. Make sure a JDK compatible with Java SE 17 is configured.
2. Check any external dependencies required by the project.
3. Open the main class or entry-point class of the selected exercise.
4. Select **Run As → Java Application**.

For projects that include tests, check the configuration of the required libraries and use **Run As → JUnit Test**, where applicable.

### External dependencies and notes

- Most exercises use only the standard Java APIs.
- The `ES20_CalculatorNewVersion` project uses the external **exp4j** library. The JAR file was not included in the supplied archive and must be added to the Eclipse Build Path. The original `.classpath` file also contains a local absolute path that needs to be updated.
- The `ES23_CountDown` project contains incomplete client-server source files that do not compile as supplied. The documentation describes the apparent exercise goal, but the code must be completed before it can be run.

### Documentation and included files

- Java source files and Eclipse project configuration files are retained in their respective projects.
- The `bin` folders and compiled `.class` files are not included because Eclipse regenerates them during compilation.
- External libraries included in the original archive are retained where available.
- Supporting documents and files supplied with individual projects are preserved.
- Existing `.settings` folders are retained where available.
- The Eclipse workspace `.metadata` folder is not part of this repository.

### Notes

The READMEs describe behaviour derived from the source code and files included in the supplied archive. The projects remain independent and have not been merged into a single application.
