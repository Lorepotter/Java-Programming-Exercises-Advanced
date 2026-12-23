# Post Office – Produttore e consumatore con buffer condiviso

## Versione Italiana

### Descrizione

Il progetto simula un ufficio postale con un postino che deposita lettere in un buffer e un robot che le preleva. Il buffer è una risorsa condivisa, limitata e circolare. I thread produttore e consumatore coordinano l’accesso tramite attesa e notifica, evitando di inserire elementi quando il buffer è pieno o prelevarli quando è vuoto.

### Funzionamento del programma

Eseguire `PostOfficeTester`. In console si osservano i depositi effettuati dal postino e i prelievi eseguiti dal robot.

### Input richiesti

Non è richiesto input interattivo: postino e robot operano sul buffer condiviso secondo i parametri del tester.

### Output prodotti

Messaggi relativi alle lettere depositate e prelevate dal buffer.

### Classi e responsabilità

### `Resource.java`

Buffer condiviso di capacità 30. Mantiene l’array, gli indici di inserimento e prelievo e il numero di elementi presenti. `deposit(int)` attende con `wait()` se il buffer è pieno, inserisce il valore e notifica i thread in attesa; `withdraw()` attende se il buffer è vuoto, estrae il valore, aggiorna gli indici e notifica gli altri thread.

### `PostMan.java`

Thread produttore. Genera un numero casuale di lettere da depositare a ogni ciclo, le inserisce nella risorsa condivisa tramite `deposit` e introduce pause casuali tra le operazioni.

### `Robot.java`

Thread consumatore. Continua a prelevare lettere dalla risorsa condivisa tramite `withdraw()` finché non viene interrotto; gestisce l’interruzione ricevuta durante l’attesa.

### `PostOfficeTester.java`

Classe di avvio. Crea la risorsa condivisa, il postino e il robot, avvia entrambi i thread, attende un intervallo e poi invia la richiesta di interruzione.

### Concetti di programmazione applicati

Modello produttore-consumatore; buffer circolare; thread; sincronizzazione; `wait`; `notifyAll`; `interrupt`; coordinamento su risorsa condivisa.

### Struttura del progetto

**Progetto Eclipse**

- `ES18_PostOffice`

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
4. Selezionare `ES18_PostOffice` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il buffer ha capacità fissa di 30 elementi. Il tester interrompe i thread dopo cinque secondi: la quantità di lettere prodotte e consumate varia in base alla temporizzazione.

---

## English Version

# Post Office – Producer and Consumer with a Shared Buffer

### Description

This project simulates a post office where a postman deposits letters into a buffer and a robot retrieves them. The buffer is a shared, bounded circular resource. The producer and consumer threads coordinate access through waiting and notification, preventing insertion when the buffer is full and retrieval when it is empty.

### Program operation

Run `PostOfficeTester`. The console displays the deposits made by the postman and the retrievals performed by the robot.

### Required input

No interactive input is required: the postman and robot operate on the shared buffer using the tester's parameters.

### Output

Messages concerning letters deposited into and retrieved from the buffer.

### Classes and responsibilities

### `Resource.java`

Shared buffer with a capacity of 30. It stores the array, insertion and retrieval indexes, and the number of elements currently present. `deposit(int)` waits using `wait()` when the buffer is full, inserts the value and notifies waiting threads; `withdraw()` waits when the buffer is empty, retrieves the value, updates the indexes and notifies the other threads.

### `PostMan.java`

Producer thread. It generates a random number of letters to deposit in each cycle, adds them to the shared resource through `deposit` and pauses for random intervals between operations.

### `Robot.java`

Consumer thread. It keeps retrieving letters from the shared resource through `withdraw()` until interrupted; it handles interruption received while waiting.

### `PostOfficeTester.java`

Entry-point class. It creates the shared resource, postman and robot, starts both threads, waits for a period and then sends the interruption request.

### Programming concepts

Producer-consumer model; circular buffer; threads; synchronization; `wait`; `notifyAll`; `interrupt`; coordination over a shared resource.

### Project structure

**Eclipse project**

- `ES18_PostOffice`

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
4. Select `ES18_PostOffice` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The buffer has a fixed capacity of 30 elements. The tester interrupts the threads after five seconds; the number of letters produced and consumed varies according to timing.
