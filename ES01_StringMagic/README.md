# String Magic – Manipolazione delle stringhe

## Versione Italiana

### Descrizione

Il progetto realizza una piccola classe per eseguire operazioni su una stringa memorizzata nell’oggetto: inversione dell’ordine dei caratteri, mascheramento delle vocali e conteggio delle occorrenze di un carattere specifico. L’applicazione è un esempio di incapsulamento dei dati e di separazione tra logica di elaborazione e interazione con l’utente.

### Funzionamento del programma

Eseguire `StringMagicTester` come applicazione Java. Inserire una parola o una frase quando richiesto e, successivamente, il carattere di cui si vuole calcolare la frequenza.

### Input richiesti

Una frase o parola e il carattere di cui calcolare la frequenza.

### Output prodotti

La stringa invertita, la stringa con le vocali mascherate e il numero di occorrenze del carattere indicato.

### Classi e responsabilità

### `StringMagic.java`

Classe che rappresenta la stringa da elaborare. Il costruttore riceve il testo e lo memorizza nel campo privato `baseString`. `reverse()` costruisce e restituisce la stringa con i caratteri in ordine inverso; `maskVowel()` sostituisce le vocali, senza distinzione tra maiuscole e minuscole, con `*`; `freq(char)` conta le occorrenze del carattere indicato; `toString()` restituisce la stringa originale.

### `StringMagicTester.java`

Classe di avvio e collaudo. Mostra le istruzioni, acquisisce da tastiera la frase e il carattere da cercare tramite `Scanner`, crea un oggetto `StringMagic` e richiama i suoi metodi visualizzando i risultati. Contiene quindi la gestione dell’interazione e non implementa direttamente gli algoritmi di manipolazione.

### Concetti di programmazione applicati

Classi e oggetti; incapsulamento; campi e costruttori; metodi che restituiscono valori; elaborazione delle stringhe; espressioni regolari per il riconoscimento delle vocali; input da console con Scanner.

### Struttura del progetto

**Progetto Eclipse**

- `ES01_StringMagic`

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
4. Selezionare `ES01_StringMagic` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il conteggio effettuato da `freq` distingue tra maiuscole e minuscole: ad esempio, `a` e `A` sono caratteri diversi. Il mascheramento delle vocali, invece, usa il flag case-insensitive e sostituisce sia le vocali minuscole sia quelle maiuscole.

---

## English Version

# String Magic – String Manipulation

### Description

This project provides a small class for performing operations on a string stored in an object: reversing the character order, masking vowels and counting the occurrences of a specified character. The application demonstrates data encapsulation and the separation between processing logic and user interaction.

### Program operation

Run `StringMagicTester` as a Java application. Enter a word or phrase when prompted, followed by the character whose frequency is to be counted.

### Required input

A word or phrase and the character whose frequency is to be counted.

### Output

The reversed string, the string with vowels masked and the number of occurrences of the specified character.

### Classes and responsibilities

### `StringMagic.java`

Represents the string to be processed. The constructor receives the text and stores it in the private `baseString` field. `reverse()` builds and returns the string with its characters in reverse order; `maskVowel()` replaces vowels, regardless of case, with `*`; `freq(char)` counts occurrences of the specified character; `toString()` returns the original string.

### `StringMagicTester.java`

Entry-point and demonstration class. It displays instructions, reads a phrase and the character to search for using `Scanner`, creates a `StringMagic` object and calls its methods, displaying the results. It handles user interaction and does not directly implement the string-processing algorithms.

### Programming concepts

Classes and objects; encapsulation; fields and constructors; methods that return values; string processing; regular expressions for vowel recognition; console input with `Scanner`.

### Project structure

**Eclipse project**

- `ES01_StringMagic`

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
4. Select `ES01_StringMagic` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The `freq` method is case-sensitive: for example, `a` and `A` are different characters. Vowel masking, on the other hand, uses the case-insensitive flag and replaces both lowercase and uppercase vowels.
