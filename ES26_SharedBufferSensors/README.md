# SharedBufferSensors – Sensori e buffer condiviso

## Descrizione

Il progetto simula cinque sensori concorrenti. Ogni sensore è rappresentato da un thread che genera dieci numeri casuali compresi tra 0 e 100 e li inserisce in una lista condivisa. I sensori attendono un secondo tra un inserimento e il successivo. Il programma principale avvia tutti i thread, ne attende la conclusione e infine stampa il numero e il contenuto dei valori raccolti.

## Classi e responsabilità

### `SharedBuffer.java`

Gestisce il buffer condiviso, rappresentato da una `List<Integer>` realizzata tramite `ArrayList`. Il metodo `aggiungiValore` è dichiarato `synchronized` per proteggere gli inserimenti concorrenti. Anche `getBuffer` è sincronizzato e restituisce una copia della lista, evitando di esporre direttamente la struttura interna.

### `Sensor.java`

Estende `Thread` e rappresenta un singolo sensore. Riceve nel costruttore un identificativo e un riferimento al buffer condiviso. Nel metodo `run` genera dieci valori casuali tramite `Random`, li aggiunge al buffer, stampa un messaggio e attende un secondo tra un ciclo e il successivo. Gestisce l'eventuale `InterruptedException` ripristinando lo stato di interruzione del thread.

### `Main.java`

Contiene il metodo `main`. Crea un unico `SharedBuffer`, istanzia cinque sensori con identificativi da 1 a 5, avvia i thread tramite `start()` e attende ciascuno tramite `join()`. Dopo la conclusione dei sensori, legge una copia del buffer e stampa il numero totale e l'elenco dei valori raccolti.

## Esecuzione

Eseguire la classe `Main` come **Java Application** in Eclipse. Non sono richiesti input da tastiera né librerie esterne.

Ogni sensore inserisce dieci valori; con cinque sensori il buffer contiene quindi **50 valori** al termine di un'esecuzione completata senza interruzioni. L'ordine dei messaggi e dei valori dipende dalla schedulazione dei thread e può variare a ogni esecuzione.

## Argomenti trattati

Programmazione concorrente; classi `Thread`; metodo `run()`; avvio con `start()`; attesa con `join()`; risorse condivise; sincronizzazione con `synchronized`; liste e `ArrayList`; generazione di numeri casuali con `Random`; `Thread.sleep()`; gestione di `InterruptedException`.

## Note

Il buffer è condiviso da tutti e cinque i sensori. La sincronizzazione dei metodi che accedono alla lista protegge le operazioni previste dal programma. `getBuffer()` restituisce una copia dei dati, non la lista interna. Il tempo complessivo è di circa dieci secondi, poiché ogni sensore esegue dieci iterazioni con una pausa di un secondo; la durata effettiva può variare in base alla pianificazione dei thread.

---

## English Version

# SharedBufferSensors – Sensors and Shared Buffer

## Description

This project simulates five concurrent sensors. Each sensor is represented by a thread that generates ten random integers between 0 and 100 and adds them to a shared list. Each sensor waits one second between insertions. The main program starts all threads, waits for them to finish, and then prints the number and contents of the collected values.

## Classes and responsibilities

### `SharedBuffer.java`

Manages the shared buffer, represented by a `List<Integer>` implemented using `ArrayList`. The `aggiungiValore` method is declared `synchronized` to protect concurrent insertions. The `getBuffer` method is also synchronized and returns a copy of the list, rather than exposing the internal data structure directly.

### `Sensor.java`

Extends `Thread` and represents a single sensor. Its constructor receives an identifier and a reference to the shared buffer. In its `run` method, it generates ten random values using `Random`, adds them to the buffer, prints a message and waits one second between iterations. It handles a possible `InterruptedException` by restoring the thread's interrupted status.

### `Main.java`

Contains the `main` method. It creates one `SharedBuffer`, instantiates five sensors with identifiers from 1 to 5, starts the threads using `start()` and waits for each one using `join()`. After all sensors have finished, it reads a copy of the buffer and prints the total number and the list of collected values.

## Execution

Run the `Main` class as a **Java Application** in Eclipse. No keyboard input or external libraries are required.

Each sensor inserts ten values; with five sensors, the buffer therefore contains **50 values** after a run that completes without interruption. The order of messages and values depends on thread scheduling and may vary between runs.

## Topics covered

Concurrent programming; `Thread` class; `run()` method; starting threads with `start()`; waiting with `join()`; shared resources; synchronization with `synchronized`; lists and `ArrayList`; random number generation with `Random`; `Thread.sleep()`; handling `InterruptedException`.

## Notes

The buffer is shared by all five sensors. Synchronization on the methods that access the list protects the operations used by this program. `getBuffer()` returns a copy of the data, not the internal list. The total execution time is approximately ten seconds, because each sensor performs ten iterations with a one-second pause; the actual duration may vary depending on thread scheduling.
