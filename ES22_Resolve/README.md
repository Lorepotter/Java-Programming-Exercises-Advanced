# Resolve – Risoluzione concorrente di nomi host

## Descrizione

Il progetto legge da un file un elenco di nomi host e ne richiede la risoluzione in indirizzi IP. Per eseguire le richieste in concorrenza utilizza un pool di thread e raccoglie i risultati tramite oggetti `Future`.

## Classi e responsabilità

### `Resolve.java`

Classe principale. `main` richiede il percorso del file, legge i nomi host con `readHostName`, crea un `ExecutorService` con un pool di thread, invia un’attività per ogni nome e conserva i relativi `Future`. Dopo aver chiuso l’invio di nuovi task, recupera i risultati con `get()` e stampa gli indirizzi IP, gestendo `InterruptedException` ed `ExecutionException`. La classe contiene anche la classe interna `ResolveTask`.

### `ResolveTask`

Classe interna privata che implementa `Callable<InetAddress>`. Conserva il nome host da risolvere e nel metodo `call()` invoca `InetAddress.getByName`. Se il nome non è risolvibile intercetta `UnknownHostException`, segnala l’host sconosciuto e restituisce `null`.

## Esecuzione

Eseguire `Resolve`, inserire il nome o il percorso del file contenente i nomi host e assicurarsi che il file sia raggiungibile dalla directory di lavoro dell’applicazione. Ogni riga del file dovrebbe contenere un nome host da risolvere.

## Argomenti trattati

Risoluzione DNS; `InetAddress`; `Callable`; `ExecutorService`; pool di thread; `Future`; esecuzione concorrente; lettura file; gestione delle eccezioni.

## Note

La classe `ResolveTask` è dichiarata all’interno di `Resolve.java`, quindi non esiste un file Java separato per essa. Il numero di thread viene impostato in base al numero di host letti; un file vuoto può quindi richiedere una gestione aggiuntiva.
