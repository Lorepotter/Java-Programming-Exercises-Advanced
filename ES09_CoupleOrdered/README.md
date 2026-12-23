# Couple Ordered – Coppia generica ordinabile

## Versione Italiana

### Descrizione

Il progetto realizza una coppia generica nella quale i due elementi sono confrontabili. Oltre a esporre e modificare i componenti, la classe offre un’operazione che dispone la coppia secondo l’ordine naturale definito dal tipo degli elementi.

### Funzionamento del programma

Eseguire `CoupleOrderedTester`.

### Input richiesti

Valori degli elementi delle coppie, definiti nel tester.

### Output prodotti

Coppie prima e dopo l'ordinamento secondo l'ordine naturale degli elementi.

### Classi e responsabilità

### `CoupleOrdered.java`

Classe generica che conserva due elementi confrontabili. Fornisce `getFirst()` e `getSecond()`, i metodi `setFirst()` e `setSecond()` per aggiornare i valori, `orderCouple()` per disporli in ordine e `toString()` per visualizzare la coppia.

### `CoupleOrderedTester.java`

Classe di avvio e collaudo. Crea coppie, prova la modifica dei componenti e richiama l’ordinamento per mostrare il risultato.

### Concetti di programmazione applicati

Generics; vincoli di tipo; `Comparable`; confronto e ordinamento; mutabilità degli oggetti; incapsulamento.

### Struttura del progetto

**Progetto Eclipse**

- `ES09_CoupleOrdered`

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
4. Selezionare `ES09_CoupleOrdered` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

L’ordinamento si basa sull’ordine naturale fornito da `compareTo` dagli elementi utilizzati.

---

## English Version

# Couple Ordered – Orderable Generic Pair

### Description

This project implements a generic pair whose two elements are comparable. In addition to exposing and modifying the components, the class provides an operation that arranges the pair according to the natural ordering defined by the element type.

### Program operation

Run `CoupleOrderedTester`.

### Required input

Pair element values defined in the tester.

### Output

Pairs before and after ordering according to the elements' natural order.

### Classes and responsibilities

### `CoupleOrdered.java`

Generic class storing two comparable elements. It provides `getFirst()` and `getSecond()`, `setFirst()` and `setSecond()` to update the values, `orderCouple()` to arrange them in order and `toString()` to display the pair.

### `CoupleOrderedTester.java`

Entry-point and demonstration class. It creates pairs, tests component updates and invokes the ordering operation to display the result.

### Programming concepts

Generics; type bounds; `Comparable`; comparison and ordering; object mutability; encapsulation.

### Project structure

**Eclipse project**

- `ES09_CoupleOrdered`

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
4. Select `ES09_CoupleOrdered` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

Ordering is based on the natural order provided by `compareTo` by the elements used.
