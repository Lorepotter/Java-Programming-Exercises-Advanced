# SimpleGUI – Interfaccia grafica con Java Swing

## Versione Italiana

### Descrizione

Il progetto realizza una semplice interfaccia grafica con **Java Swing**. La finestra contiene un campo di testo nella parte superiore e, nella parte centrale, un pulsante e un'etichetta. Quando l'utente preme il pulsante, il testo inserito viene copiato nell'etichetta.

### Funzionamento del programma

Eseguire la classe `Main` come **Java Application** in Eclipse, in un ambiente desktop con supporto grafico. Inserire un testo nel campo superiore e premere **Premimi!**: il contenuto verrà visualizzato nell'etichetta accanto al pulsante.

### Input richiesti

Testo digitato dall'utente nel campo di testo della finestra.

### Output prodotti

Il testo inserito viene visualizzato nell'etichetta dopo la pressione del pulsante.

### Classi e responsabilità

### `SimpleGUI.java`

Estende `JFrame` e realizza la finestra principale. Imposta titolo, dimensioni, layout e comportamento di chiusura. Crea due `JPanel` con layout `FlowLayout`, un `JTextField`, un `JButton` e una `JLabel`. Registra un `ActionListener` sul pulsante: nel metodo `actionPerformed` il testo del campo viene assegnato all'etichetta tramite `setText`. La classe dichiara inoltre `serialVersionUID`, ereditando la serializzabilità da `JFrame`.

### `Main.java`

Contiene il metodo `main` e avvia l'applicazione creando un'istanza di `SimpleGUI`. La costruzione della finestra ne completa l'inizializzazione e la rende visibile.

### Concetti di programmazione applicati

Java Swing; `JFrame`; `JPanel`; `JLabel`; `JTextField`; `JButton`; `BorderLayout`; `FlowLayout`; gestione degli eventi; `ActionListener`; `ActionEvent`; metodo `actionPerformed`; serializzazione e `serialVersionUID`.

### Struttura del progetto

**Progetto Eclipse**

- `ES25_SimpleGUI`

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
4. Selezionare `ES25_SimpleGUI` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il progetto utilizza esclusivamente le librerie standard incluse in Java. L'interfaccia è semplice e dimostrativa: il testo viene trasferito all'etichetta in risposta all'evento di pressione del pulsante.

---

## English Version

# SimpleGUI – Graphical User Interface with Java Swing

### Description

This project creates a simple graphical user interface using **Java Swing**. The window contains a text field at the top and, in the central area, a button and a label. When the user presses the button, the text entered in the field is copied into the label.

### Program operation

Run the `Main` class as a **Java Application** in Eclipse, in a desktop environment with graphical support. Enter text in the field at the top and press the button labelled **Premimi!**: the content will appear in the label next to the button.

### Required input

Text entered by the user in the window's text field.

### Output

The entered text is displayed in the label after the button is pressed.

### Classes and responsibilities

### `SimpleGUI.java`

Extends `JFrame` and implements the main window. It sets the title, size, layout and close operation. It creates two `JPanel` containers using `FlowLayout`, a `JTextField`, a `JButton` and a `JLabel`. An `ActionListener` is registered on the button: its `actionPerformed` method assigns the text field's content to the label by calling `setText`. The class also declares `serialVersionUID`, inherited serialization support coming from `JFrame`.

### `Main.java`

Contains the `main` method and starts the application by creating an instance of `SimpleGUI`. Constructing the window completes its initialization and makes it visible.

### Programming concepts

Java Swing; `JFrame`; `JPanel`; `JLabel`; `JTextField`; `JButton`; `BorderLayout`; `FlowLayout`; event handling; `ActionListener`; `ActionEvent`; the `actionPerformed` method; serialization and `serialVersionUID`.

### Project structure

**Eclipse project**

- `ES25_SimpleGUI`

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
4. Select `ES25_SimpleGUI` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The project uses only the standard libraries included with Java. The interface is a simple demonstration: the text is transferred to the label in response to the button-press event.
