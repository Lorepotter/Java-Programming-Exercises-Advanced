# Books Shop – Filtraggio di una raccolta di libri

## Versione Italiana

### Descrizione

Il progetto modella libri e una raccolta gestita da un componente dedicato. Il filtraggio viene realizzato tramite predicati, così da separare la condizione di selezione dei libri dall’operazione che attraversa la raccolta e restituisce quelli che soddisfano il criterio.

### Funzionamento del programma

Eseguire `BooksShopTester` per vedere gli esempi di selezione dei libri.

### Input richiesti

Libri e criteri di selezione definiti nel tester.

### Output prodotti

Elenco dei libri che soddisfano i predicati di filtraggio.

### Classi e responsabilità

### `Book.java`

Classe che rappresenta un libro e ne conserva titolo, autore e prezzo. I metodi getter consentono di leggere i dati, mentre `toString()` restituisce una descrizione del libro.

### `BookPredicative.java`

Interfaccia funzionale che definisce il metodo `test` per stabilire se un libro soddisfa una condizione. Può essere implementata con una classe anonima o con un’espressione lambda.

### `ManagerBooks.java`

Classe responsabile della gestione e del filtraggio della raccolta. `filterBooks` esamina i libri e seleziona quelli per cui il predicato restituisce esito positivo.

### `BooksShopTester.java`

Classe di avvio e collaudo. Crea i libri e la raccolta, definisce criteri di selezione e richiama il filtraggio mostrando i risultati.

### Concetti di programmazione applicati

Classi di dominio; interfacce funzionali; predicati; espressioni lambda; collezioni; filtraggio e separazione delle responsabilità.

### Struttura del progetto

**Progetto Eclipse**

- `ES10_BooksShop`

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
4. Selezionare `ES10_BooksShop` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Le condizioni di filtraggio effettivamente disponibili dipendono dai predicati costruiti nel tester.

---

## English Version

# Books Shop – Filtering a Collection of Books

### Description

This project models books and a collection managed by a dedicated component. Filtering is implemented through predicates, separating the book-selection condition from the operation that traverses the collection and returns the books that satisfy the criterion.

### Program operation

Run `BooksShopTester` to see the book-selection examples.

### Required input

Books and selection criteria defined in the tester.

### Output

The list of books that satisfy the filtering predicates.

### Classes and responsibilities

### `Book.java`

Represents a book and stores its title, author and price. Getter methods provide access to the data, while `toString()` returns a description of the book.

### `BookPredicative.java`

Functional interface defining the `test` method to determine whether a book satisfies a condition. It can be implemented using an anonymous class or a lambda expression.

### `ManagerBooks.java`

Responsible for managing and filtering the collection. `filterBooks` examines the books and selects those for which the predicate returns `true`.

### `BooksShopTester.java`

Entry-point and demonstration class. It creates the books and collection, defines selection criteria and invokes the filtering operation, displaying the results.

### Programming concepts

Domain classes; functional interfaces; predicates; lambda expressions; collections; filtering and separation of responsibilities.

### Project structure

**Eclipse project**

- `ES10_BooksShop`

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
4. Select `ES10_BooksShop` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The available filtering conditions depend on the predicates created in the tester.
