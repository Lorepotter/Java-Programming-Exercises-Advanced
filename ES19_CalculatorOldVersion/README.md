# Calculator Old Version – Calcolatrice grafica Swing

## Versione Italiana

### Descrizione

Il progetto realizza una calcolatrice desktop tramite Swing. L’utente compone un’espressione usando i pulsanti della finestra e può richiedere il calcolo, cancellare l’input o eliminare l’ultimo carattere. La logica di gestione dell’espressione e del risultato è contenuta nella classe della finestra.

### Funzionamento del programma

Eseguire `CalculatorTester` in un ambiente desktop grafico. Utilizzare i pulsanti della finestra per comporre un’espressione e richiederne il calcolo.

### Input richiesti

Espressioni numeriche inserite tramite i pulsanti della calcolatrice.

### Output prodotti

Risultato dell'espressione e messaggi di errore previsti dall'interfaccia.

### Classi e responsabilità

### `MyFrame.java`

Finestra principale della calcolatrice. Costruisce display, area dei pulsanti e messaggi di errore; associa gli `ActionListener` ai pulsanti. Gestisce l’input e lo stato dell’espressione, riconosce numeri e operatori, aggiorna le etichette, elimina l’ultima cifra, azzera i valori e calcola il risultato usando la logica implementata nella classe.

### `CalculatorTester.java`

Classe di avvio. Crea `MyFrame` e rende visibile la finestra.

### Concetti di programmazione applicati

Swing; interfacce grafiche; eventi e `ActionListener`; gestione dello stato dell’input; validazione di operatori e numeri; calcolo numerico con classi `BigInteger` e `BigDecimal`.

### Struttura del progetto

**Progetto Eclipse**

- `ES19_CalculatorOldVersion`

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
4. Selezionare `ES19_CalculatorOldVersion` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Questa è la versione precedente della calcolatrice, distinta dal progetto `ES20_CalculatorNewVersion`. Le funzionalità effettive sono quelle implementate nel sorgente di questa cartella.

---

## English Version

# Calculator Old Version – Swing Graphical Calculator

### Description

This project implements a desktop calculator using Swing. The user builds an expression with the window buttons and can request a calculation, clear the input or delete the last character. Expression and result management logic is contained in the window class.

### Program operation

Run `CalculatorTester` in a desktop graphical environment. Use the window buttons to build an expression and request its calculation.

### Required input

Numeric expressions entered using the calculator buttons.

### Output

The expression result and any error messages provided by the interface.

### Classes and responsibilities

### `MyFrame.java`

Main calculator window. It creates the display, button area and error messages, and registers `ActionListener` instances for the buttons. It manages input and expression state, recognizes numbers and operators, updates labels, deletes the last digit, resets values and calculates the result using the logic implemented in the class.

### `CalculatorTester.java`

Entry-point class. It creates `MyFrame` and makes the window visible.

### Programming concepts

Swing; graphical interfaces; events and `ActionListener`; input-state management; validation of operators and numbers; numeric calculation using `BigInteger` and `BigDecimal`.

### Project structure

**Eclipse project**

- `ES19_CalculatorOldVersion`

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
4. Select `ES19_CalculatorOldVersion` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

This is the earlier calculator version, distinct from `ES20_CalculatorNewVersion`. Its actual features are those implemented in the source file in this folder.
