# LambdaExpressionExample – Interfaccia funzionale ed espressioni lambda

## Versione Italiana

### Descrizione

Il progetto mostra come definire e utilizzare un'interfaccia funzionale generica per applicare un'operazione a ciascun elemento di un array di stringhe. Nel programma principale viene definita un'espressione lambda che inverte i caratteri di ogni stringa. Il risultato è un nuovo array contenente le stringhe trasformate.

### Funzionamento del programma

Eseguire la classe `LambdaExample` come **Java Application** in Eclipse. Il programma non richiede input da tastiera né librerie esterne.

L'output atteso è:

```text
Array trasformato: [olleH, dlrow, avaJ, adbmaL]
```

### Input richiesti

Non è richiesto input interattivo: l'array e la funzione lambda sono definiti nel metodo `main`.

### Output prodotti

Un nuovo array contenente le stringhe trasformate dalla lambda.

### Classi e responsabilità

### `FunctionInterface.java`

Definisce l'interfaccia funzionale generica `FunctionInterface<A, B>`. Il metodo astratto `applica(A parametro)` riceve un valore di tipo `A` e restituisce un valore di tipo `B`. L'interfaccia contiene un solo metodo astratto ed è quindi utilizzabile con un'espressione lambda.

### `LambdaUtils.java`

Contiene il metodo statico `applicaLambda`, che riceve un array di stringhe e un'implementazione di `FunctionInterface<String, String>`. Applica la funzione a ogni elemento e restituisce un nuovo array con i risultati.

### `LambdaExample.java`

Contiene il metodo `main`. Crea l'array iniziale (`Hello`, `world`, `Java`, `Lambda`), definisce una lambda che percorre ogni stringa dall'ultimo al primo carattere e richiama `LambdaUtils.applicaLambda`. Infine stampa l'array trasformato.

### Concetti di programmazione applicati

Interfacce funzionali; interfacce generiche; parametri di tipo; espressioni lambda; passaggio di funzioni come parametri; array; manipolazione delle stringhe; `String.length()`; `String.charAt()`.

### Struttura del progetto

**Progetto Eclipse**

- `ES24_LambdaExpressionExample`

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
4. Selezionare `ES24_LambdaExpressionExample` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

L'interfaccia `FunctionInterface<A, B>` è definita nel progetto e non coincide con `java.util.function.Function`. La lambda implementa il metodo `applica` dell'interfaccia personalizzata. `LambdaUtils` crea un nuovo array e non modifica quello ricevuto come parametro.

---

## English Version

# LambdaExpressionExample – Functional Interface and Lambda Expressions

### Description

This project demonstrates how to define and use a generic functional interface to apply an operation to every element of a string array. The main program defines a lambda expression that reverses the characters in each string. The result is a new array containing the transformed strings.

### Program operation

Run the `LambdaExample` class as a **Java Application** in Eclipse. The program does not require keyboard input or external libraries.

Expected output:

```text
Transformed array: [olleH, dlrow, avaJ, adbmaL]
```

### Required input

No interactive input is required: the array and lambda function are defined in the `main` method.

### Output

A new array containing the strings transformed by the lambda expression.

### Classes and responsibilities

### `FunctionInterface.java`

Defines the generic functional interface `FunctionInterface<A, B>`. Its abstract method `applica(A parametro)` receives a value of type `A` and returns a value of type `B`. The interface has a single abstract method and can therefore be used with a lambda expression.

### `LambdaUtils.java`

Provides the static method `applicaLambda`, which receives a string array and an implementation of `FunctionInterface<String, String>`. It applies the function to each element and returns a new array containing the results.

### `LambdaExample.java`

Contains the `main` method. It creates the initial array (`Hello`, `world`, `Java`, `Lambda`), defines a lambda that traverses each string from its last character to its first, and calls `LambdaUtils.applicaLambda`. Finally, it prints the transformed array.

### Programming concepts

Functional interfaces; generic interfaces; type parameters; lambda expressions; passing functions as parameters; arrays; string manipulation; `String.length()`; `String.charAt()`.

### Project structure

**Eclipse project**

- `ES24_LambdaExpressionExample`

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
4. Select `ES24_LambdaExpressionExample` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

`FunctionInterface<A, B>` is defined within this project and is not the same as `java.util.function.Function`. The lambda implements the custom interface's `applica` method. `LambdaUtils` creates a new array and does not modify the array passed as an argument.
