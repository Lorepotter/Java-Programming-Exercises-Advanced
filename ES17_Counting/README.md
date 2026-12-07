# Counting – Accesso sincronizzato a un contatore condiviso

## Descrizione

Il progetto simula più processi concorrenti che modificano un unico contatore condiviso. Alcuni thread lo incrementano e altri lo decrementano. I metodi di modifica sono sincronizzati per impedire che più thread eseguano contemporaneamente la sezione critica.

## Classi e responsabilità

### `Counter.java`

Risorsa condivisa. Mantiene il valore del contatore e offre `increment()` e `decrement()`, entrambi dichiarati `synchronized`, per rendere atomiche le singole operazioni di aggiornamento e stampa.

### `CompetingProc.java`

Thread concorrente che riceve il contatore, il tipo di operazione da eseguire e il numero massimo di iterazioni. In `run()` ripete gli incrementi o i decrementi in base al segno del valore ricevuto, con una pausa tra le operazioni.

### `TestMutex.java`

Classe di avvio. Crea un contatore iniziale e un insieme di 30 thread con direzione e numero di operazioni casuali; avvia tutti i thread e usa `join()` per attendere che terminino.

## Esecuzione

Eseguire `TestMutex`. Il programma avvia i thread e stampa le variazioni del contatore fino al completamento di tutti i processi.

## Argomenti trattati

Concorrenza; risorse condivise; sezioni critiche; sincronizzazione con `synchronized`; `Thread`; `join`; generazione di parametri casuali.

## Note

La sincronizzazione protegge i singoli metodi di incremento e decremento. Il risultato finale dipende dai valori casuali generati e dall’esecuzione dei thread.
