# Counting – Accesso sincronizzato a un contatore condiviso

## Versione Italiana

### Descrizione

Il progetto simula più processi concorrenti che modificano un unico contatore condiviso. Alcuni thread lo incrementano e altri lo decrementano. I metodi di modifica sono sincronizzati per impedire che più thread eseguano contemporaneamente la sezione critica.

### Funzionamento del programma

Eseguire `TestMutex`. Il programma avvia i thread e stampa le variazioni del contatore fino al completamento di tutti i processi.

### Input richiesti

Non è richiesto input interattivo: il tester genera le operazioni e i parametri dei thread.

### Output prodotti

Valore del contatore durante le operazioni concorrenti.

### Classi e responsabilità

### `Counter.java`

Risorsa condivisa. Mantiene il valore del contatore e offre `increment()` e `decrement()`, entrambi dichiarati `synchronized`, per rendere atomiche le singole operazioni di aggiornamento e stampa.

### `CompetingProc.java`

Thread concorrente che riceve il contatore, il tipo di operazione da eseguire e il numero massimo di iterazioni. In `run()` ripete gli incrementi o i decrementi in base al segno del valore ricevuto, con una pausa tra le operazioni.

### `TestMutex.java`

Classe di avvio. Crea un contatore iniziale e un insieme di 30 thread con direzione e numero di operazioni casuali; avvia tutti i thread e usa `join()` per attendere che terminino.

### Concetti di programmazione applicati

Concorrenza; risorse condivise; sezioni critiche; sincronizzazione con `synchronized`; `Thread`; `join`; generazione di parametri casuali.

### Struttura del progetto

**Progetto Eclipse**

- `ES17_Counting`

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
4. Selezionare `ES17_Counting` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

La sincronizzazione protegge i singoli metodi di incremento e decremento. Il risultato finale dipende dai valori casuali generati e dall’esecuzione dei thread.

---

## English Version

# Counting – Synchronized Access to a Shared Counter

### Description

This project simulates multiple concurrent processes modifying a single shared counter. Some threads increment it while others decrement it. The update methods are synchronized to prevent multiple threads from executing the critical section at the same time.

### Program operation

Run `TestMutex`. The program starts the threads and prints the counter changes until all processes have completed.

### Required input

No interactive input is required: the tester generates the thread operations and parameters.

### Output

The counter value as concurrent operations are performed.

### Classes and responsibilities

### `Counter.java`

Shared resource. It stores the counter value and provides `increment()` and `decrement()`, both declared `synchronized`, to make each individual update-and-print operation atomic.

### `CompetingProc.java`

Concurrent thread that receives the counter, the operation type and the maximum number of iterations. In `run()`, it repeats increments or decrements according to the sign of the received value, pausing between operations.

### `TestMutex.java`

Entry-point class. It creates an initial counter and a set of 30 threads with random directions and operation counts; it starts all threads and uses `join()` to wait for them to finish.

### Programming concepts

Concurrency; shared resources; critical sections; synchronization with `synchronized`; `Thread`; `join`; generation of random parameters.

### Project structure

**Eclipse project**

- `ES17_Counting`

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
4. Select `ES17_Counting` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

Synchronization protects the individual increment and decrement methods. The final result depends on the randomly generated values and thread execution.
