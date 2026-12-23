# Square – Specializzazione della classe Rectangle

## Versione Italiana

### Descrizione

Il progetto definisce un quadrato come specializzazione di `java.awt.Rectangle`. Il costruttore riceve le coordinate del centro e la lunghezza del lato, calcolando la posizione del rettangolo in modo che il quadrato risulti centrato. La classe mantiene la proprietà fondamentale per cui larghezza e altezza devono coincidere.

### Funzionamento del programma

Eseguire `SquareTester` e seguire le richieste a console per inserire le dimensioni dei quadrati.

### Input richiesti

Dimensioni del quadrato richieste dalla classe di test tramite console.

### Output prodotti

Dimensioni, area e risultati delle verifiche sulla validità delle dimensioni e sul confronto tra quadrati.

### Classi e responsabilità

### `Square.java`

Estende `Rectangle` e rappresenta un quadrato. Il costruttore posiziona il quadrato a partire dal centro e dal lato; `setSize(int)` imposta entrambe le dimensioni allo stesso valore; `setSize(int,int)` rifiuta dimensioni diverse lanciando `IllegalArgumentException`. `getArea()` calcola l’area e `toString()` restituisce lato e coordinate. È inoltre presente `equals` per confrontare posizione e larghezza.

### `SquareTester.java`

Classe di avvio e collaudo. Acquisisce da tastiera le dimensioni dei quadrati, crea gli oggetti, verifica l’impostazione delle dimensioni e mostra i risultati dei calcoli e dei confronti.

### Concetti di programmazione applicati

Ereditarietà da una classe della libreria standard; ridefinizione e sovraccarico dei metodi; invarianti di una classe; eccezioni; geometria di base.

### Struttura del progetto

**Progetto Eclipse**

- `ES04_Square`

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
4. Selezionare `ES04_Square` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

La classe dipende da `java.awt.Rectangle`, incluso nella piattaforma Java. Il metodo `equals` presente nel progetto effettua un cast diretto dell’argomento: è quindi opportuno passargli un oggetto `Square`.

---

## English Version

# Square – Specializing the Rectangle Class

### Description

This project defines a square as a specialization of `java.awt.Rectangle`. The constructor receives the centre coordinates and side length, then calculates the rectangle position so that the square is centred. The class preserves the defining property that width and height must be equal.

### Program operation

Run `SquareTester` and follow the console prompts to enter the square dimensions.

### Required input

Square dimensions requested by the tester through the console.

### Output

Dimensions, area and results of checks concerning valid dimensions and square comparison.

### Classes and responsibilities

### `Square.java`

Extends `Rectangle` and represents a square. The constructor positions the square using its centre and side length; `setSize(int)` sets both dimensions to the same value; `setSize(int,int)` rejects different dimensions by throwing `IllegalArgumentException`. `getArea()` calculates the area and `toString()` returns the side length and coordinates. An `equals` method is also provided to compare position and width.

### `SquareTester.java`

Entry-point and demonstration class. It reads square dimensions from the console, creates the objects, checks dimension setting and displays calculation and comparison results.

### Programming concepts

Inheritance from a standard-library class; method overriding and overloading; class invariants; exceptions; basic geometry.

### Project structure

**Eclipse project**

- `ES04_Square`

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
4. Select `ES04_Square` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The class depends on `java.awt.Rectangle`, which is included in the Java platform. The project's `equals` method directly casts its argument, so it should be passed a `Square` object.
