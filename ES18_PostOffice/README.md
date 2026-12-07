# Post Office – Produttore e consumatore con buffer condiviso

## Descrizione

Il progetto simula un ufficio postale con un postino che deposita lettere in un buffer e un robot che le preleva. Il buffer è una risorsa condivisa, limitata e circolare. I thread produttore e consumatore coordinano l’accesso tramite attesa e notifica, evitando di inserire elementi quando il buffer è pieno o prelevarli quando è vuoto.

## Classi e responsabilità

### `Resource.java`

Buffer condiviso di capacità 30. Mantiene l’array, gli indici di inserimento e prelievo e il numero di elementi presenti. `deposit(int)` attende con `wait()` se il buffer è pieno, inserisce il valore e notifica i thread in attesa; `withdraw()` attende se il buffer è vuoto, estrae il valore, aggiorna gli indici e notifica gli altri thread.

### `PostMan.java`

Thread produttore. Genera un numero casuale di lettere da depositare a ogni ciclo, le inserisce nella risorsa condivisa tramite `deposit` e introduce pause casuali tra le operazioni.

### `Robot.java`

Thread consumatore. Continua a prelevare lettere dalla risorsa condivisa tramite `withdraw()` finché non viene interrotto; gestisce l’interruzione ricevuta durante l’attesa.

### `PostOfficeTester.java`

Classe di avvio. Crea la risorsa condivisa, il postino e il robot, avvia entrambi i thread, attende un intervallo e poi invia la richiesta di interruzione.

## Esecuzione

Eseguire `PostOfficeTester`. In console si osservano i depositi effettuati dal postino e i prelievi eseguiti dal robot.

## Argomenti trattati

Modello produttore-consumatore; buffer circolare; thread; sincronizzazione; `wait`; `notifyAll`; `interrupt`; coordinamento su risorsa condivisa.

## Note

Il buffer ha capacità fissa di 30 elementi. Il tester interrompe i thread dopo cinque secondi: la quantità di lettere prodotte e consumate varia in base alla temporizzazione.
