# Couple Mixed – Coppia generica con elementi di tipo diverso

## Versione Italiana

### Descrizione

Il progetto estende il concetto di coppia generica permettendo di memorizzare due elementi che possono appartenere a tipi differenti. La classe espone i due valori e mette a disposizione un controllo per verificare se i due componenti appartengono alla stessa classe.

### Funzionamento del programma

Eseguire `CoupleMixedTester` per osservare gli esempi di coppie omogenee ed eterogenee.

### Input richiesti

Valori dei due elementi delle coppie, definiti nel tester.

### Output prodotti

Contenuto delle coppie e risultato del controllo di omogeneità dei tipi.

### Classi e responsabilità

### `CoupleMixed.java`

Classe generica con due parametri di tipo indipendenti, uno per il primo elemento e uno per il secondo. `getFirst()` e `getSecond()` restituiscono i componenti; `checkOmogenity()` verifica l’omogeneità dei tipi secondo il controllo implementato; `toString()` descrive la coppia.

### `CoupleMixedTester.java`

Classe di avvio e collaudo. Crea coppie con elementi dello stesso tipo e con elementi di tipo differente, quindi mostra i valori e il risultato del controllo di omogeneità.

### Concetti di programmazione applicati

Generics con più parametri di tipo; tipi diversi nella stessa struttura; introspezione del tipo a runtime; `getClass`; rappresentazione testuale.

### Struttura del progetto

**Progetto Eclipse**

- `ES08_CoupleMixed`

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
4. Selezionare `ES08_CoupleMixed` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il controllo di omogeneità è quello implementato nel codice del progetto e non costituisce un vincolo statico imposto dal compilatore.

---

## English Version

# Couple Mixed – Generic Pair with Different Element Types

### Description

This project extends the concept of a generic pair by allowing the two elements to belong to different types. The class exposes both values and provides a check to determine whether the two components belong to the same class.

### Program operation

Run `CoupleMixedTester` to see examples of homogeneous and heterogeneous pairs.

### Required input

Values of the two pair elements defined in the tester.

### Output

Pair contents and the result of the type-homogeneity check.

### Classes and responsibilities

### `CoupleMixed.java`

Generic class with two independent type parameters, one for each element. `getFirst()` and `getSecond()` return the components; `checkOmogenity()` checks type homogeneity according to the implemented logic; `toString()` describes the pair.

### `CoupleMixedTester.java`

Entry-point and demonstration class. It creates pairs containing elements of the same type and of different types, then displays their values and the result of the homogeneity check.

### Programming concepts

Generics with multiple type parameters; different types in the same data structure; runtime type inspection; `getClass`; string representation.

### Project structure

**Eclipse project**

- `ES08_CoupleMixed`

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
4. Select `ES08_CoupleMixed` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The homogeneity check follows the implementation in the project code; it is not a compile-time constraint enforced by the compiler.
