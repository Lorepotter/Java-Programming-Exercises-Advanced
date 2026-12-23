# Calculator New Version – Calcolatrice con valutazione di espressioni

## Versione Italiana

### Descrizione

Il progetto presenta una versione più evoluta della calcolatrice grafica. L’interfaccia Swing consente di costruire espressioni, calcolarle, correggere l’input, azzerare la schermata e consultare una cronologia dei risultati. La valutazione dell’espressione viene delegata alla libreria esterna exp4j, con un operatore di potenza personalizzato e conversione del risultato in `BigDecimal`.

### Funzionamento del programma

Prima di eseguire il progetto, configurare correttamente la libreria exp4j nel Build Path di Eclipse. Successivamente eseguire `CalculatorTester` in un ambiente desktop grafico.

### Input richiesti

Espressioni matematiche inserite tramite i pulsanti della calcolatrice.

### Output prodotti

Risultato dell'espressione, eventuali messaggi di errore e cronologia dei calcoli.

### Classi e responsabilità

### `MyFrame.java`

Finestra e logica principale della calcolatrice. Crea i pannelli, le etichette e i pulsanti; associa i listener alle azioni. `updateInput` aggiorna l’espressione corrente; `calculateAndShowResult` valuta l’espressione e mostra il risultato o l’errore; `evaluateExpression` costruisce l’espressione exp4j e registra l’operatore di potenza; `deleteOneDigit` elimina l’ultimo carattere; `resetCalculator` azzera lo stato; `appendToHistory` registra i risultati e `showHistory` visualizza la cronologia.

### `CalculatorTester.java`

Classe di avvio. Crea la finestra `MyFrame` e la rende visibile.

### Concetti di programmazione applicati

Swing; gestione degli eventi; espressioni matematiche; librerie esterne; exp4j; operatori personalizzati; `BigDecimal`; cronologia dei calcoli; gestione degli errori.

### Struttura del progetto

**Progetto Eclipse**

- `ES20_CalculatorNewVersion`

**File e cartelle principali**

- `src/` – codice sorgente Java del progetto.
- `.project` e `.classpath` – file di configurazione Eclipse, se presenti.
- `.settings/` – impostazioni del progetto Eclipse, se presenti.
- `bin/` e i file `.class` compilati sono generati durante la compilazione e non costituiscono il codice sorgente.

### Dipendenze e librerie

- Il progetto utilizza la libreria esterna `exp4j` per la valutazione delle espressioni matematiche. Il relativo JAR deve essere disponibile nel Build Path di Eclipse.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository.
4. Selezionare `ES20_CalculatorNewVersion` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

La libreria exp4j è una dipendenza esterna: il JAR non è incluso nell’archivio originale e il percorso presente nel classpath può riferirsi al computer su cui il progetto è stato sviluppato. Occorre quindi aggiungere il JAR disponibile e aggiornare il Build Path. La potenza è registrata come operatore personalizzato.

---

## English Version

# Calculator New Version – Expression-Evaluating Calculator

### Description

This project presents an enhanced version of the graphical calculator. The Swing interface allows users to build and evaluate expressions, edit the input, clear the display and consult a calculation history. Expression evaluation is delegated to the external exp4j library, with a custom power operator and conversion of the result to `BigDecimal`.

### Program operation

Before running the project, configure the exp4j library in the Eclipse Build Path. Then run `CalculatorTester` in a desktop graphical environment.

### Required input

Mathematical expressions entered using the calculator buttons.

### Output

The expression result, any error messages and the calculation history.

### Classes and responsibilities

### `MyFrame.java`

Main calculator window and logic. It creates panels, labels and buttons, and registers listeners for the actions. `updateInput` updates the current expression; `calculateAndShowResult` evaluates it and displays the result or an error; `evaluateExpression` builds the exp4j expression and registers the power operator; `deleteOneDigit` removes the last character; `resetCalculator` clears the state; `appendToHistory` records results and `showHistory` displays the history.

### `CalculatorTester.java`

Entry-point class. It creates the `MyFrame` window and makes it visible.

### Programming concepts

Swing; event handling; mathematical expressions; external libraries; exp4j; custom operators; `BigDecimal`; calculation history; error handling.

### Project structure

**Eclipse project**

- `ES20_CalculatorNewVersion`

**Main files and folders**

- `src/` – the project's Java source code.
- `.project` and `.classpath` – Eclipse configuration files, where present.
- `.settings/` – Eclipse project settings, where present.
- `bin/` and compiled `.class` files are generated during compilation and are not source files.

### Dependencies and libraries

- The project uses the external `exp4j` library to evaluate mathematical expressions. Its JAR must be available in the Eclipse Build Path.

### Development environment

- Language: Java.
- IDE: Eclipse.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the repository's root folder.
4. Select `ES20_CalculatorNewVersion` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The exp4j library is an external dependency: its JAR is not included in the original archive and the path in the classpath may refer to the computer on which the project was developed. Add the available JAR and update the Build Path. The power operation is registered as a custom operator.
