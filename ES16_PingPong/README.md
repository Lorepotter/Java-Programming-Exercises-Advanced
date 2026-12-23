# Ping Pong – Esecuzione concorrente di thread

## Versione Italiana

### Descrizione

Il progetto avvia più thread che stampano messaggi differenti a intervalli regolari. I thread lavorano contemporaneamente e vengono fermati dal programma principale dopo un intervallo di tempo prestabilito.

### Funzionamento del programma

Eseguire `PingPongTester`. In console compariranno i messaggi dei thread intercalati secondo la pianificazione del sistema operativo.

### Input richiesti

Non è richiesto input interattivo: i thread utilizzano i messaggi e i parametri definiti nel tester.

### Output prodotti

Messaggi stampati dai thread concorrenti, con ordine dipendente dalla schedulazione.

### Classi e responsabilità

### `PingPong.java`

Thread che conserva il messaggio da stampare e un flag `running` che controlla il ciclo di esecuzione. `run()` stampa ripetutamente il messaggio e attende un secondo tra una stampa e l’altra; `stopRunning()` imposta il flag per chiedere l’arresto.

### `PingPongTester.java`

Classe di avvio. Crea una lista di thread `PingPong`, li avvia con `start()`, attende cinque secondi e poi richiede a ciascuno di terminare tramite `stopRunning()`.

### Concetti di programmazione applicati

Thread; concorrenza; metodo `run`; avvio con `start`; `sleep`; coordinamento tra thread; terminazione controllata.

### Struttura del progetto

**Progetto Eclipse**

- `ES16_PingPong`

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
4. Selezionare `ES16_PingPong` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

L’ordine esatto delle stampe può variare a ogni esecuzione. Il flag `running` non è dichiarato `volatile` né protetto da sincronizzazione nel codice originale: il progetto è utile come esercizio introduttivo, ma non costituisce un modello completo di arresto thread-safe.

---

## English Version

# Ping Pong – Concurrent Thread Execution

### Description

This project starts multiple threads that print different messages at regular intervals. The threads run concurrently and are stopped by the main program after a predefined period.

### Program operation

Run `PingPongTester`. The console displays messages from the threads interleaved according to the operating system's scheduling.

### Required input

No interactive input is required: the threads use the messages and parameters defined in the tester.

### Output

Messages printed by concurrent threads; their order depends on scheduling.

### Classes and responsibilities

### `PingPong.java`

Thread that stores the message to print and a `running` flag controlling its execution loop. `run()` repeatedly prints the message and waits one second between prints; `stopRunning()` sets the flag to request termination.

### `PingPongTester.java`

Entry-point class. It creates a list of `PingPong` threads, starts them with `start()`, waits five seconds and then asks each thread to terminate by calling `stopRunning()`.

### Programming concepts

Threads; concurrency; `run`; starting threads with `start`; `sleep`; coordination between threads; controlled termination.

### Project structure

**Eclipse project**

- `ES16_PingPong`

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
4. Select `ES16_PingPong` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The exact print order may vary between runs. In the original code, the `running` flag is neither declared `volatile` nor protected by synchronization. The project is therefore useful as an introductory exercise, but it is not a complete thread-safe termination pattern.
