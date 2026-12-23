# Count Down – Applicazione client-server TCP

## Versione Italiana

### Descrizione

Il progetto realizza un conto alla rovescia tramite comunicazione client-server TCP. Il client si connette al server sulla porta 5000 e invia il valore iniziale 100. Il server legge il valore e restituisce progressivamente i numeri da 100 a zero, con un intervallo di un secondo tra gli invii. Ogni connessione viene gestita da un thread dedicato.

### Funzionamento del programma

Avviare prima `SimpleServer` e successivamente eseguire `SimpleClient` come applicazione Java. Il client visualizza il conto alla rovescia da 100 a zero. Il server deve essere già in ascolto sulla porta 5000 prima della connessione del client.

### Input richiesti

Il client invia il valore iniziale 100 al server TCP in ascolto sulla porta 5000.

### Output prodotti

Il server invia i valori del conto alla rovescia da 100 a zero; il client li visualizza in console.

### Classi e responsabilità

### `SimpleServer.java`

Avvia un server TCP sulla porta 5000, attende le connessioni in ingresso e crea un `ServerThread` per ogni socket client accettato. Avvia il thread, consentendo al server di continuare ad accettare altri client.
### `ServerThread.java`

Gestisce una singola connessione client. Legge il valore iniziale inviato dal client, lo converte in intero e invia i valori del conto alla rovescia tramite lo stream di output, attendendo un secondo tra un valore e il successivo. Gestisce le eccezioni di comunicazione, interruzione e formato numerico non valido e chiude il socket al termine.
### `SimpleClient.java`

Si connette a `localhost` sulla porta 5000, invia il valore 100 e legge le righe ricevute dal server, stampando in console ogni valore del conto alla rovescia fino alla chiusura della connessione.

### Concetti di programmazione applicati

Architettura client-server; socket TCP; `ServerSocket`; `Socket`; stream di input/output; thread per la gestione delle connessioni; protocolli applicativi.

### Struttura del progetto

**Progetto Eclipse**

- `ES23_CountDown`

**File e cartelle principali**

- `src/` – codice sorgente Java del progetto.
- `.project` e `.classpath` – file di configurazione Eclipse, se presenti.
- `.settings/` – impostazioni del progetto Eclipse, se presenti.
- `bin/` e i file `.class` compilati sono generati durante la compilazione e non costituiscono il codice sorgente.

### Dipendenze e librerie

- Sono utilizzate le API standard Java per socket TCP, stream e thread.
- Non sono richieste librerie esterne.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository.
4. Selezionare `ES23_CountDown` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il server gestisce ogni connessione accettata tramite un thread separato. Client e server comunicano attraverso righe di testo su TCP. Il client si connette a `localhost`, quindi entrambe le applicazioni possono essere eseguite sullo stesso computer. Non sono necessarie librerie esterne.

---

## English Version

# Count Down – TCP Client-Server Application

### Description

This project implements a client-server countdown using TCP network communication. The client connects to the server on port 5000 and sends the initial value 100. The server reads the value and sends the countdown values, from 100 down to zero, at one-second intervals. Each client connection is handled by a dedicated thread.

### Program operation

Start `SimpleServer` first. Then run `SimpleClient` as a Java application. The client displays the countdown from 100 to zero. The server must be running and listening on port 5000 before the client connects.

### Required input

The client sends the initial value 100 to the TCP server listening on port 5000.

### Output

The server sends the countdown values from 100 to zero; the client displays them in the console.

### Classes and responsibilities

### `SimpleServer.java`

Starts a TCP server on port 5000, waits for incoming connections and creates a `ServerThread` for each accepted client socket. The thread is started immediately, allowing the server to continue accepting other clients.

### `ServerThread.java`

Handles one client connection. It reads the initial value sent by the client, converts it to an integer and sends the countdown values through the output stream, waiting one second between values. It handles communication, interruption and invalid-number exceptions, and closes the socket when finished.

### `SimpleClient.java`

Connects to `localhost` on port 5000, sends the value 100 and reads the lines received from the server, printing each countdown value to the console until the connection is closed.

### Programming concepts

Client-server architecture; TCP sockets; `ServerSocket`; `Socket`; input and output streams; `Scanner`; `PrintWriter`; threads; `start()` and `run()`; `Thread.sleep()`; exception handling.

### Project structure

**Eclipse project**

- `ES23_CountDown`

**Main files and folders**

- `src/` – the project's Java source code.
- `.project` and `.classpath` – Eclipse configuration files, where present.
- `.settings/` – Eclipse project settings, where present.
- `bin/` and compiled `.class` files are generated during compilation and are not source files.

### Dependencies and libraries

- The project uses standard Java APIs for TCP sockets, streams and threads.
- No external libraries are required.

### Development environment

- Language: Java.
- IDE: Eclipse.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the repository's root folder.
4. Select `ES23_CountDown` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The server handles each accepted connection in a separate thread. The client and server communicate through text lines over TCP. The client connects to `localhost`, so both applications can run on the same computer. No external libraries are required.
