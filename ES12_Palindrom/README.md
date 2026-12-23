# Palindrom – Verifica di parole palindrome con predicato

## Versione Italiana

### Descrizione

Il progetto verifica se una parola è palindroma, cioè se può essere letta nello stesso modo da sinistra a destra e da destra a sinistra. La condizione di verifica è incapsulata in un predicato, che viene utilizzato dal programma di prova.

### Funzionamento del programma

Eseguire `PalindromWordsTester` per visualizzare gli esiti delle verifiche.

### Input richiesti

Parole definite nel tester da verificare.

### Output prodotti

Esito del controllo che indica se ciascuna parola soddisfa il criterio di palindromo.

### Classi e responsabilità

### `PalindromPredicative.java`

Interfaccia funzionale che dichiara `isPalindrom`, il metodo che determina se la parola ricevuta soddisfa la condizione di palindromia.

### `PalindromWordsTester.java`

Classe di avvio e collaudo. Prepara le parole da verificare, definisce il predicato tramite l’implementazione prevista nel codice e stampa l’esito del controllo.

### Concetti di programmazione applicati

Interfacce funzionali; predicati; espressioni lambda; elaborazione di stringhe; confronto tra sequenze di caratteri.

### Struttura del progetto

**Progetto Eclipse**

- `ES12_Palindrom`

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
4. Selezionare `ES12_Palindrom` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

La verifica segue esattamente i criteri implementati nel predicato del progetto; non si devono presumere normalizzazioni aggiuntive di spazi, punteggiatura o maiuscole se non presenti nel codice.

---

## English Version

# Palindrom – Checking Palindrome Words with a Predicate

### Description

This project checks whether a word is a palindrome, meaning that it can be read in the same way from left to right and from right to left. The checking condition is encapsulated in a predicate used by the demonstration program.

### Program operation

Run `PalindromWordsTester` to display the check results.

### Required input

Words defined in the tester for checking.

### Output

The result indicating whether each word satisfies the palindrome condition.

### Classes and responsibilities

### `PalindromPredicative.java`

Functional interface declaring `isPalindrom`, the method that determines whether the supplied word satisfies the palindrome condition.

### `PalindromWordsTester.java`

Entry-point and demonstration class. It prepares the words to be checked, defines the predicate through the implementation provided in the code and prints the outcome.

### Programming concepts

Functional interfaces; predicates; lambda expressions; string processing; comparison of character sequences.

### Project structure

**Eclipse project**

- `ES12_Palindrom`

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
4. Select `ES12_Palindrom` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The check follows exactly the criteria implemented in the project's predicate. Additional normalization of spaces, punctuation or letter case should not be assumed unless it is present in the code.
