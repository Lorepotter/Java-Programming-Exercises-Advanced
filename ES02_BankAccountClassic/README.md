# Bank Account Classic – Gestione di un conto corrente

## Descrizione

Il progetto modella un singolo conto bancario attraverso una classe che conserva il saldo e un numero identificativo assegnato progressivamente. Sono disponibili operazioni di deposito e prelievo con controlli sugli importi. Un programma a menu consente di provare le operazioni e di applicare al saldo un interesse espresso in percentuale.

## Classi e responsabilità

### `BankAccount.java`

Classe di dominio che rappresenta il conto. Il costruttore assegna un numero progressivo tramite il contatore statico `lastAssignedNumberr` e inizializza il saldo a zero. `deposit(double)` accetta soltanto importi positivi e incrementa il saldo; `withdraw(double)` accetta importi positivi non superiori al saldo e lo decrementa. I metodi `getBalance()` e `getAccountNumber()` espongono i dati in sola lettura, mentre `toString()` restituisce una descrizione del conto.

### `BankAccountTester.java`

Classe contenente il `main` e l’interfaccia testuale. Crea il conto e ripropone un menu per depositare, prelevare, applicare interessi, visualizzare il saldo o uscire. I metodi privati `deposit`, `withdraw` e `addInterest` leggono l’importo, gestiscono gli input numerici non validi e delegano le modifiche alla classe `BankAccount`.

## Esecuzione

Eseguire `BankAccountTester`. Dal menu usare `D` seguito da un importo per depositare, `W` seguito da un importo per prelevare, `A` seguito dalla percentuale per applicare gli interessi, `B` per visualizzare il saldo e `Q` per terminare.

## Argomenti trattati

Incapsulamento; campi statici; identificativi progressivi; validazione dei dati; metodi booleani; menu testuale; gestione delle eccezioni di conversione numerica.

## Note

Il progetto contiene una sola tipologia di conto. Il tasso di interesse non è una proprietà persistente della classe: viene calcolato nel tester come percentuale del saldo e accreditato richiamando `deposit`.
