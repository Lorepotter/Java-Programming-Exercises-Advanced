# Printer – Interfacce e implementazioni di stampanti

## Descrizione

Il progetto mostra come descrivere un comportamento comune mediante un’interfaccia e realizzarlo in classi differenti. Il comportamento considerato è la stampa: le implementazioni rappresentano tecnologie diverse, mentre il programma di prova richiama il metodo comune attraverso i relativi oggetti.

## Classi e responsabilità

### `Printer.java`

Interfaccia che dichiara il comportamento comune `print()`. Definisce il contratto che le classi concrete devono implementare.

### `Inkjet.java`

Implementazione di `Printer` che rappresenta una stampante a getto d’inchiostro e fornisce la propria versione di `print()`.

### `Laser.java`

Implementazione di `Printer` che rappresenta una stampante laser e fornisce la propria versione di `print()`.

### `Technology.java`

Interfaccia presente nel progetto che dichiara anch’essa il comportamento `print()`, offrendo un ulteriore esempio di definizione di un contratto.

### `PrinterTester.java`

Classe di avvio e collaudo. Crea le implementazioni disponibili e ne richiama il comportamento di stampa per mostrarne le differenti risposte.

## Esecuzione

Eseguire `PrinterTester` per visualizzare il comportamento delle implementazioni.

## Argomenti trattati

Interfacce; implementazione di metodi; polimorfismo; programmazione orientata ai contratti; separazione tra dichiarazione del comportamento e realizzazione.

## Note

La descrizione riguarda solo i tipi effettivamente presenti nella cartella del progetto.
