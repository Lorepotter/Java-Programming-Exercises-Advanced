# Printer – Interfacce e implementazioni di stampanti

## Versione Italiana

### Descrizione

Il progetto mostra come descrivere un comportamento comune mediante un’interfaccia e realizzarlo in classi differenti. Il comportamento considerato è la stampa: le implementazioni rappresentano tecnologie diverse, mentre il programma di prova richiama il metodo comune attraverso i relativi oggetti.

### Funzionamento del programma

Eseguire `PrinterTester` per visualizzare il comportamento delle implementazioni.

### Input richiesti

Non è richiesto input interattivo: il tester crea le implementazioni di stampante.

### Output prodotti

Messaggi prodotti dalle diverse implementazioni del metodo di stampa.

### Classi e responsabilità

### `Printer.java`

Interfaccia che dichiara il comportamento comune `print()`. Definisce il contratto che le classi concrete devono implementare.

### `Inkjet.java`

Implementazione di `Printer` che rappresenta una stampante a getto d’inchiostro e fornisce la propria versione di `print()`.

### `Laser.java`

Implementazione di `Printer` che rappresenta una stampante laser e fornisce la propria versione di `print()`.

### `Technology.java`

Interfaccia presente nel progetto che dichiara anch’essa il comportamento `print()`, offrendo un ulteriore esempio di definizione di un contratto.

### `PrinterTester.java`

Classe di avvio e collaudo. Crea le implementazioni disponibili e ne richiama il comportamento di stampa per mostrarne le differenti risposte.

### Concetti di programmazione applicati

Interfacce; implementazione di metodi; polimorfismo; programmazione orientata ai contratti; separazione tra dichiarazione del comportamento e realizzazione.

### Struttura del progetto

**Progetto Eclipse**

- `ES06_Printer`

**File e cartelle principali**

- `src/` – codice sorgente Java del progetto.
- `.project` e `.classpath` – file di configurazione Eclipse, se presenti.
- `.settings/` – impostazioni del progetto Eclipse, se presenti.
- `bin/` e i file `.class` compilati sono generati durante la compilazione e non costituiscono il codice sorgente.

### Dipendenze e librerie

- Il progetto utilizza le API standard della piattaforma Java.
- Non sono richieste librerie esterne.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository.
4. Selezionare `ES06_Printer` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

La descrizione riguarda solo i tipi effettivamente presenti nella cartella del progetto.

---

## English Version

# Printer – Interfaces and Printer Implementations

### Description

This project shows how to describe common behaviour through an interface and implement it in different classes. The behaviour considered is printing: the implementations represent different technologies, while the demonstration program invokes the common method on the corresponding objects.

### Program operation

Run `PrinterTester` to display the behaviour of the implementations.

### Required input

No interactive input is required: the tester creates the printer implementations.

### Output

Messages produced by the different implementations of the print method.

### Classes and responsibilities

### `Printer.java`

Interface declaring the common `print()` behaviour. It defines the contract that concrete classes must implement.

### `Inkjet.java`

Implementation of `Printer` representing an inkjet printer and providing its own version of `print()`.

### `Laser.java`

Implementation of `Printer` representing a laser printer and providing its own version of `print()`.

### `Technology.java`

An interface included in the project that also declares the `print()` behaviour, providing another example of a contract definition.

### `PrinterTester.java`

Entry-point and demonstration class. It creates the available implementations and invokes their printing behaviour to show their different responses.

### Programming concepts

Interfaces; method implementation; polymorphism; contract-based programming; separation between behaviour declaration and implementation.

### Project structure

**Eclipse project**

- `ES06_Printer`

**Main files and folders**

- `src/` – the project's Java source code.
- `.project` and `.classpath` – Eclipse configuration files, where present.
- `.settings/` – Eclipse project settings, where present.
- `bin/` and compiled `.class` files are generated during compilation and are not source files.

### Dependencies and libraries

- The project uses standard Java platform APIs.
- No external libraries are required.

### Development environment

- Language: Java.
- IDE: Eclipse.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the repository's root folder.
4. Select `ES06_Printer` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

This description covers only the types actually present in the project folder.
