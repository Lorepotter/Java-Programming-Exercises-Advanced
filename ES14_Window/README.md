# Window – Prima finestra grafica con Swing

## Versione Italiana

### Descrizione

Il progetto realizza una semplice applicazione grafica desktop con Swing. La finestra viene costruita e configurata in una classe dedicata, mentre una classe di avvio crea l’interfaccia e la rende visibile.

### Funzionamento del programma

Eseguire `WindowTester`. È necessario un ambiente desktop con supporto grafico: l’applicazione Swing non è adatta a un terminale privo di interfaccia grafica.

### Input richiesti

Azioni dell'utente sui componenti della finestra grafica, secondo quanto implementato.

### Output prodotti

Finestra Swing e risposte agli eventi gestiti dall'interfaccia.

### Classi e responsabilità

### `MyFrame.java`

Classe che estende `JFrame` e costruisce la finestra. Si occupa delle proprietà grafiche, dell’inizializzazione dei componenti e della gestione degli eventi previsti. Implementa `ActionListener` per reagire alle azioni dell’utente.

### `WindowTester.java`

Classe di avvio. Il metodo `main` crea un oggetto `MyFrame` e rende visibile la finestra.

### Concetti di programmazione applicati

Java Swing; `JFrame`; componenti grafici; layout; gestione degli eventi; `ActionListener`; separazione tra finestra e classe di avvio.

### Struttura del progetto

**Progetto Eclipse**

- `ES14_Window`

**File e cartelle principali**

- `src/` – codice sorgente Java del progetto.
- `.project` e `.classpath` – file di configurazione Eclipse, se presenti.
- `.settings/` – impostazioni del progetto Eclipse, se presenti.
- `bin/` e i file `.class` compilati sono generati durante la compilazione e non costituiscono il codice sorgente.

### Dipendenze e librerie

- Il progetto utilizza Java Swing, incluso nella piattaforma Java.
- Non sono richieste altre librerie esterne, salvo quanto indicato sopra.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository.
4. Selezionare `ES14_Window` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il comportamento concreto della finestra e dei controlli è quello definito nel sorgente `MyFrame.java`.

---

## English Version

# Window – First Graphical Window with Swing

### Description

This project creates a simple desktop graphical application using Swing. The window is built and configured in a dedicated class, while an entry-point class creates the interface and makes it visible.

### Program operation

Run `WindowTester`. A desktop environment with graphical support is required: the Swing application cannot be used in a terminal without a graphical interface.

### Required input

User actions on the graphical window components, as implemented.

### Output

The Swing window and its responses to the events handled by the interface.

### Classes and responsibilities

### `MyFrame.java`

Extends `JFrame` and builds the window. It manages graphical properties, component initialization and the event handling defined by the project. It implements `ActionListener` to respond to user actions.

### `WindowTester.java`

Entry-point class. Its `main` method creates a `MyFrame` object and makes the window visible.

### Programming concepts

Java Swing; `JFrame`; GUI components; layouts; event handling; `ActionListener`; separation between the window and the entry-point class.

### Project structure

**Eclipse project**

- `ES14_Window`

**Main files and folders**

- `src/` – the project's Java source code.
- `.project` and `.classpath` – Eclipse configuration files, where present.
- `.settings/` – Eclipse project settings, where present.
- `bin/` and compiled `.class` files are generated during compilation and are not source files.

### Dependencies and libraries

- The project uses Java Swing, which is included in the Java platform.
- No other external libraries are required, except as noted above.

### Development environment

- Language: Java.
- IDE: Eclipse.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the repository's root folder.
4. Select `ES14_Window` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The actual behaviour of the window and its controls is defined in the `MyFrame.java` source file.
