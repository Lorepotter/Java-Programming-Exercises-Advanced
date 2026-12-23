# Fruits – Gerarchia di frutti e contenitore con peso

## Versione Italiana

### Descrizione

Il progetto rappresenta diversi tipi di frutto attraverso una classe comune e sottoclassi specifiche. I frutti possiedono un peso e possono essere inseriti in un contenitore che accumula il peso complessivo. Il codice introduce anche una gestione dedicata delle condizioni di peso non ammesse tramite un’eccezione personalizzata.

### Funzionamento del programma

Eseguire `FruitsTester` per avviare le prove della gerarchia e del contenitore.

### Input richiesti

Non è richiesto input interattivo: il tester crea i frutti e il contenitore.

### Output prodotti

Descrizioni dei frutti, peso complessivo del contenitore ed eventuali messaggi relativi alle condizioni di peso non valide.

### Classi e responsabilità

### `Fruit.java`

Classe base dei frutti. Conserva il peso e fornisce `getWeight()` per leggerlo; `toString()` restituisce una descrizione comune.

### `Apple.java`

Specializza `Fruit` per rappresentare una mela e personalizza la rappresentazione testuale del frutto.

### `Orange.java`

Specializza `Fruit` per rappresentare un’arancia e personalizza la rappresentazione testuale.

### `Peach.java`

Specializza `Fruit` per rappresentare una pesca e personalizza la rappresentazione testuale.

### `FruitBasket.java`

Rappresenta il contenitore dei frutti. Mantiene la raccolta e calcola il peso complessivo tramite `getWeight()`. `addFruits` gestisce l’inserimento dei frutti e i controlli previsti dal progetto.

### `WeightException.java`

Eccezione dedicata alle condizioni di peso non valide definite dal progetto; permette di distinguere tali situazioni dagli errori generici.

### `FruitsTester.java`

Classe di avvio e collaudo. Crea gli oggetti frutto e il contenitore, prova l’inserimento e mostra i dati e il peso risultante.

### Concetti di programmazione applicati

Ereditarietà; polimorfismo; classi specializzate; composizione o aggregazione di oggetti; eccezioni personalizzate; calcolo di valori aggregati.

### Struttura del progetto

**Progetto Eclipse**

- `ES05_Fruits`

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
4. Selezionare `ES05_Fruits` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Le classi incluse in questa descrizione sono esclusivamente quelle presenti nel progetto `ES05_Fruits`.

---

## English Version

# Fruits – Fruit Hierarchy and Weighted Container

### Description

This project represents different types of fruit through a common class and specific subclasses. Each fruit has a weight and can be added to a container that accumulates the total weight. The code also introduces dedicated handling of invalid weight conditions through a custom exception.

### Program operation

Run `FruitsTester` to start the demonstrations of the hierarchy and container.

### Required input

No interactive input is required: the tester creates the fruit objects and the container.

### Output

Fruit descriptions, total container weight and any messages concerning invalid weight conditions.

### Classes and responsibilities

### `Fruit.java`

Base class for fruits. It stores the weight and provides `getWeight()` to read it; `toString()` returns a common description.

### `Apple.java`

Specializes `Fruit` to represent an apple and customizes the fruit's string representation.

### `Orange.java`

Specializes `Fruit` to represent an orange and customizes its string representation.

### `Peach.java`

Specializes `Fruit` to represent a peach and customizes its string representation.

### `FruitBasket.java`

Represents the fruit container. It stores the collection and calculates its total weight through `getWeight()`. `addFruits` handles adding fruit and the checks defined by the project.

### `WeightException.java`

Custom exception for invalid weight conditions defined by the project, allowing these cases to be distinguished from generic errors.

### `FruitsTester.java`

Entry-point and demonstration class. It creates fruit objects and the container, tests insertion and displays the data and resulting weight.

### Programming concepts

Inheritance; polymorphism; specialized classes; object composition or aggregation; custom exceptions; calculation of aggregate values.

### Project structure

**Eclipse project**

- `ES05_Fruits`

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
4. Select `ES05_Fruits` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The classes described here are only those included in the `ES05_Fruits` project.
