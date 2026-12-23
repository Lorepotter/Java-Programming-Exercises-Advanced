# LambdaExpressionExample – Interfaccia funzionale ed espressioni lambda

## Descrizione

Il progetto mostra come definire e utilizzare un'interfaccia funzionale generica per applicare un'operazione a ciascun elemento di un array di stringhe. Nel programma principale viene definita un'espressione lambda che inverte i caratteri di ogni stringa. Il risultato è un nuovo array contenente le stringhe trasformate.

## Classi e responsabilità

### `FunctionInterface.java`

Definisce l'interfaccia funzionale generica `FunctionInterface<A, B>`. Il metodo astratto `applica(A parametro)` riceve un valore di tipo `A` e restituisce un valore di tipo `B`. L'interfaccia contiene un solo metodo astratto ed è quindi utilizzabile con un'espressione lambda.

### `LambdaUtils.java`

Contiene il metodo statico `applicaLambda`, che riceve un array di stringhe e un'implementazione di `FunctionInterface<String, String>`. Applica la funzione a ogni elemento e restituisce un nuovo array con i risultati.

### `LambdaExample.java`

Contiene il metodo `main`. Crea l'array iniziale (`Hello`, `world`, `Java`, `Lambda`), definisce una lambda che percorre ogni stringa dall'ultimo al primo carattere e richiama `LambdaUtils.applicaLambda`. Infine stampa l'array trasformato.

## Esecuzione

Eseguire la classe `LambdaExample` come **Java Application** in Eclipse. Il programma non richiede input da tastiera né librerie esterne.

L'output atteso è:

```text
Array trasformato: [olleH, dlrow, avaJ, adbmaL]
```

## Argomenti trattati

Interfacce funzionali; interfacce generiche; parametri di tipo; espressioni lambda; passaggio di funzioni come parametri; array; manipolazione delle stringhe; `String.length()`; `String.charAt()`.

## Note

L'interfaccia `FunctionInterface<A, B>` è definita nel progetto e non coincide con `java.util.function.Function`. La lambda implementa il metodo `applica` dell'interfaccia personalizzata. `LambdaUtils` crea un nuovo array e non modifica quello ricevuto come parametro.

---

## English Version

# LambdaExpressionExample – Functional Interface and Lambda Expressions

## Description

This project demonstrates how to define and use a generic functional interface to apply an operation to every element of a string array. The main program defines a lambda expression that reverses the characters in each string. The result is a new array containing the transformed strings.

## Classes and responsibilities

### `FunctionInterface.java`

Defines the generic functional interface `FunctionInterface<A, B>`. Its abstract method `applica(A parametro)` receives a value of type `A` and returns a value of type `B`. The interface has a single abstract method and can therefore be used with a lambda expression.

### `LambdaUtils.java`

Provides the static method `applicaLambda`, which receives a string array and an implementation of `FunctionInterface<String, String>`. It applies the function to each element and returns a new array containing the results.

### `LambdaExample.java`

Contains the `main` method. It creates the initial array (`Hello`, `world`, `Java`, `Lambda`), defines a lambda that traverses each string from its last character to its first, and calls `LambdaUtils.applicaLambda`. Finally, it prints the transformed array.

## Execution

Run the `LambdaExample` class as a **Java Application** in Eclipse. The program does not require keyboard input or external libraries.

Expected output:

```text
Array trasformato: [olleH, dlrow, avaJ, adbmaL]
```

## Topics covered

Functional interfaces; generic interfaces; type parameters; lambda expressions; passing functions as parameters; arrays; string manipulation; `String.length()`; `String.charAt()`.

## Notes

`FunctionInterface<A, B>` is defined within this project and is not the same as `java.util.function.Function`. The lambda implements the custom interface's `applica` method. `LambdaUtils` creates a new array and does not modify the array passed as an argument.
