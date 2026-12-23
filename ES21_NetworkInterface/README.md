# Network Interface – Enumerazione delle interfacce di rete

## Versione Italiana

### Descrizione

Il progetto utilizza le API di rete standard di Java per ottenere l’elenco delle interfacce di rete disponibili sul computer. Per ogni interfaccia stampa il nome e gli indirizzi IP associati.

### Funzionamento del programma

Eseguire `EnumerateNetworkInterfaces`. L’output dipende dalle schede e dalle interfacce di rete presenti e attive sul computer.

### Input richiesti

Non è richiesto input interattivo: il programma interroga le interfacce di rete del sistema.

### Output prodotti

Elenco delle interfacce di rete e relativi indirizzi IP disponibili.

### Classi e responsabilità

### `EnumerateNetworkInterfaces.java`

Unica classe del progetto e punto di ingresso dell’applicazione. `main` richiama `NetworkInterface.getNetworkInterfaces()`, scorre le interfacce restituite e, per ciascuna, scorre gli indirizzi ottenuti con `getInetAddresses()`. Gestisce l’eventuale `SocketException`.

### Concetti di programmazione applicati

Networking Java; `NetworkInterface`; `InetAddress`; enumerazioni; indirizzi IP; gestione delle eccezioni di rete.

### Struttura del progetto

**Progetto Eclipse**

- `ES21_NetworkInterface`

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
4. Selezionare `ES21_NetworkInterface` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il progetto usa esclusivamente API incluse nella piattaforma Java. L’elenco visualizzato varia in funzione del sistema e della configurazione di rete.

---

## English Version

# Network Interface – Enumerating Network Interfaces

### Description

This project uses Java's standard networking APIs to retrieve the list of network interfaces available on the computer. For each interface, it prints the name and associated IP addresses.

### Program operation

Run `EnumerateNetworkInterfaces`. The output depends on the network adapters and interfaces available and active on the computer.

### Required input

No interactive input is required: the application queries the system's network interfaces.

### Output

The list of available network interfaces and their IP addresses.

### Classes and responsibilities

### `EnumerateNetworkInterfaces.java`

The only class in the project and the application entry point. `main` calls `NetworkInterface.getNetworkInterfaces()`, iterates through the returned interfaces and, for each one, iterates through the addresses obtained with `getInetAddresses()`. It handles a possible `SocketException`.

### Programming concepts

Java networking; `NetworkInterface`; `InetAddress`; enumeration; IP addresses; handling network exceptions.

### Project structure

**Eclipse project**

- `ES21_NetworkInterface`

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
4. Select `ES21_NetworkInterface` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The project uses only APIs included in the Java platform. The displayed list varies according to the system and its network configuration.
