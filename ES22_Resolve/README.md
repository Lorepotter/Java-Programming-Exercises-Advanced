# Resolve – Risoluzione concorrente di nomi host

## Versione Italiana

### Descrizione

Il progetto legge da un file un elenco di nomi host e ne richiede la risoluzione in indirizzi IP. Per eseguire le richieste in concorrenza utilizza un pool di thread e raccoglie i risultati tramite oggetti `Future`.

### Funzionamento del programma

Eseguire `Resolve`, inserire il nome o il percorso del file contenente i nomi host e assicurarsi che il file sia raggiungibile dalla directory di lavoro dell’applicazione. Ogni riga del file dovrebbe contenere un nome host da risolvere.

### Input richiesti

Percorso o nome del file contenente gli hostname da risolvere.

### Output prodotti

Indirizzi IP associati agli hostname risolti e messaggi per i nomi non risolvibili.

### Classi e responsabilità

### `Resolve.java`

Classe principale. `main` richiede il percorso del file, legge i nomi host con `readHostName`, crea un `ExecutorService` con un pool di thread, invia un’attività per ogni nome e conserva i relativi `Future`. Dopo aver chiuso l’invio di nuovi task, recupera i risultati con `get()` e stampa gli indirizzi IP, gestendo `InterruptedException` ed `ExecutionException`. La classe contiene anche la classe interna `ResolveTask`.

### `ResolveTask`

Classe interna privata che implementa `Callable<InetAddress>`. Conserva il nome host da risolvere e nel metodo `call()` invoca `InetAddress.getByName`. Se il nome non è risolvibile intercetta `UnknownHostException`, segnala l’host sconosciuto e restituisce `null`.

### Concetti di programmazione applicati

Risoluzione DNS; `InetAddress`; `Callable`; `ExecutorService`; pool di thread; `Future`; esecuzione concorrente; lettura file; gestione delle eccezioni.

### Struttura del progetto

**Progetto Eclipse**

- `ES22_Resolve`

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
4. Selezionare `ES22_Resolve` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

La classe `ResolveTask` è dichiarata all’interno di `Resolve.java`, quindi non esiste un file Java separato per essa. Il numero di thread viene impostato in base al numero di host letti; un file vuoto può quindi richiedere una gestione aggiuntiva.

---

## English Version

# Resolve – Concurrent Hostname Resolution

### Description

This project reads a list of hostnames from a file and resolves them into IP addresses. It uses a thread pool to perform the requests concurrently and collects the results through `Future` objects.

### Program operation

Run `Resolve`, enter the name or path of the file containing the hostnames, and make sure the file is accessible from the application's working directory. Each line of the file should contain a hostname to resolve.

### Required input

The path or name of the file containing the hostnames to resolve.

### Output

IP addresses associated with resolved hostnames and messages for names that cannot be resolved.

### Classes and responsibilities

### `Resolve.java`

Main class. `main` requests the file path, reads hostnames using `readHostName`, creates an `ExecutorService` with a thread pool, submits one task for each hostname and stores the corresponding `Future` objects. After shutting down further task submission, it retrieves the results using `get()` and prints the IP addresses, handling `InterruptedException` and `ExecutionException`. The class also contains the inner `ResolveTask` class.

### `ResolveTask`

Private inner class implementing `Callable<InetAddress>`. It stores the hostname to resolve and calls `InetAddress.getByName` in its `call()` method. If the name cannot be resolved, it catches `UnknownHostException`, reports the unknown host and returns `null`.

### Programming concepts

DNS resolution; `InetAddress`; `Callable`; `ExecutorService`; thread pools; `Future`; concurrent execution; file reading; exception handling.

### Project structure

**Eclipse project**

- `ES22_Resolve`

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
4. Select `ES22_Resolve` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The `ResolveTask` class is declared inside `Resolve.java`, so there is no separate Java source file for it. The number of threads is set according to the number of hostnames read; an empty file may therefore require additional handling.
