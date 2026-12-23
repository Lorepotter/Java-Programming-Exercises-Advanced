# Couple – Coppia generica di elementi confrontabili

## Versione Italiana

### Descrizione

Il progetto introduce una classe generica che contiene due elementi dello stesso tipo. La classe consente di accedere ai due valori, invertirne l’ordine e determinare il minore sfruttando il contratto `Comparable` del tipo utilizzato.

### Funzionamento del programma

Eseguire `CoupleTester` per visualizzare le prove sulla coppia.

### Input richiesti

Valori degli elementi delle coppie, definiti nel tester.

### Output prodotti

Rappresentazione delle coppie, coppie invertite e risultato del confronto per individuare l'elemento minore.

### Classi e responsabilità

### `Couple.java`

Classe generica che memorizza due elementi dello stesso tipo. I metodi `getFirst()` e `getSecond()` restituiscono i componenti; `reverse()` crea/restituisce la coppia con ordine invertito; `minor()` confronta i due elementi tramite `compareTo` e restituisce quello minore; `toString()` produce una rappresentazione testuale.

### `CoupleTester.java`

Classe di avvio e collaudo. Istanzia coppie con tipi compatibili con il confronto richiesto e prova accesso, inversione, visualizzazione e individuazione dell’elemento minore.

### Concetti di programmazione applicati

Generics; parametri di tipo; vincoli sui tipi; interfaccia `Comparable`; confronto di oggetti; metodi che restituiscono oggetti generici.

### Struttura del progetto

**Progetto Eclipse**

- `ES07_Couple`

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
4. Selezionare `ES07_Couple` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il confronto è possibile per i tipi che soddisfano il vincolo `Comparable` previsto dalla dichiarazione della classe.

---

## English Version

# Couple – Generic Pair of Comparable Elements

### Description

This project introduces a generic class that stores two elements of the same type. The class provides access to both values, can reverse their order and can determine the smaller element by using the `Comparable` contract of the selected type.

### Program operation

Run `CoupleTester` to display the pair demonstrations.

### Required input

Pair element values defined in the tester.

### Output

Pair representations, reversed pairs and the result of the comparison used to find the smaller element.

### Classes and responsibilities

### `Couple.java`

Generic class storing two elements of the same type. `getFirst()` and `getSecond()` return the components; `reverse()` creates or returns the pair with the order reversed; `minor()` compares the two elements through `compareTo` and returns the smaller one; `toString()` provides a textual representation.

### `CoupleTester.java`

Entry-point and demonstration class. It instantiates pairs whose types support the required comparison and demonstrates access, reversal, display and retrieval of the smaller element.

### Programming concepts

Generics; type parameters; bounded type parameters; the `Comparable` interface; object comparison; methods returning generic objects.

### Project structure

**Eclipse project**

- `ES07_Couple`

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
4. Select `ES07_Couple` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

Comparison is available for types that satisfy the `Comparable` bound specified in the class declaration.
