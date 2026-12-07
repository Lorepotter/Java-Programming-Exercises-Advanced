# Network Interface – Enumerazione delle interfacce di rete

## Descrizione

Il progetto utilizza le API di rete standard di Java per ottenere l’elenco delle interfacce di rete disponibili sul computer. Per ogni interfaccia stampa il nome e gli indirizzi IP associati.

## Classi e responsabilità

### `EnumerateNetworkInterfaces.java`

Unica classe del progetto e punto di ingresso dell’applicazione. `main` richiama `NetworkInterface.getNetworkInterfaces()`, scorre le interfacce restituite e, per ciascuna, scorre gli indirizzi ottenuti con `getInetAddresses()`. Gestisce l’eventuale `SocketException`.

## Esecuzione

Eseguire `EnumerateNetworkInterfaces`. L’output dipende dalle schede e dalle interfacce di rete presenti e attive sul computer.

## Argomenti trattati

Networking Java; `NetworkInterface`; `InetAddress`; enumerazioni; indirizzi IP; gestione delle eccezioni di rete.

## Note

Il progetto usa esclusivamente API incluse nella piattaforma Java. L’elenco visualizzato varia in funzione del sistema e della configurazione di rete.
