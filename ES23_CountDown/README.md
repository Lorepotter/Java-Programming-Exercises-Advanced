# Count Down – Esercizio client-server TCP (sorgenti incompleti)

## Descrizione

Il progetto contiene i sorgenti di un esercizio client-server che intende realizzare un conto alla rovescia tramite comunicazione di rete. Il client dovrebbe inviare un valore al server e il server dovrebbe restituire progressivamente i valori del conto alla rovescia. Tuttavia, i sorgenti presenti nell’archivio sono incompleti e contengono istruzioni e riferimenti non validi: il progetto documenta quindi il tentativo di implementazione, ma non costituisce un’applicazione pronta all’esecuzione.

## Classi e responsabilità

### `SimpleServer.java`

Classe che dovrebbe avviare il server TCP sulla porta 5000, accettare una connessione e creare un thread dedicato alla gestione della comunicazione. Nel sorgente attuale la connessione accettata non viene passata correttamente al thread e il ciclo di gestione non è completato.

### `ServerThread.java`

Thread che dovrebbe gestire la comunicazione con un client, leggere il numero iniziale e inviare i valori del conto alla rovescia con una pausa tra un invio e il successivo. Il codice contiene chiamate e tipi non validi e non è compilabile nello stato fornito.

### `SimpleClient.java`

Classe che dovrebbe connettersi al server sulla porta 5000, inviare il valore iniziale e leggere i messaggi ricevuti fino al termine del conto alla rovescia. Il sorgente presenta dichiarazioni, nomi di classi e istruzioni incompleti o errati.

## Esecuzione

Il progetto non è compilabile né eseguibile nello stato presente nell’archivio. È necessario completare e correggere i sorgenti prima di poter avviare il server e il client.

## Argomenti trattati

Architettura client-server; socket TCP; `ServerSocket`; `Socket`; stream di input/output; thread per la gestione delle connessioni; protocolli applicativi.

## Note

Questa documentazione descrive l’obiettivo deducibile dai sorgenti, distinguendolo dalle funzionalità effettivamente operative. Non sono presenti classi di test aggiuntive né un’implementazione funzionante completa.
