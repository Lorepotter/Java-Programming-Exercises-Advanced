# Ping Pong – Esecuzione concorrente di thread

## Descrizione

Il progetto avvia più thread che stampano messaggi differenti a intervalli regolari. I thread lavorano contemporaneamente e vengono fermati dal programma principale dopo un intervallo di tempo prestabilito.

## Classi e responsabilità

### `PingPong.java`

Thread che conserva il messaggio da stampare e un flag `running` che controlla il ciclo di esecuzione. `run()` stampa ripetutamente il messaggio e attende un secondo tra una stampa e l’altra; `stopRunning()` imposta il flag per chiedere l’arresto.

### `PingPongTester.java`

Classe di avvio. Crea una lista di thread `PingPong`, li avvia con `start()`, attende cinque secondi e poi richiede a ciascuno di terminare tramite `stopRunning()`.

## Esecuzione

Eseguire `PingPongTester`. In console compariranno i messaggi dei thread intercalati secondo la pianificazione del sistema operativo.

## Argomenti trattati

Thread; concorrenza; metodo `run`; avvio con `start`; `sleep`; coordinamento tra thread; terminazione controllata.

## Note

L’ordine esatto delle stampe può variare a ogni esecuzione. Il flag `running` non è dichiarato `volatile` né protetto da sincronizzazione nel codice originale: il progetto è utile come esercizio introduttivo, ma non costituisce un modello completo di arresto thread-safe.
