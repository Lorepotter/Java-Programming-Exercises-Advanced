# Bank Account Ereditary – Ereditarietà e specializzazione dei conti

## Descrizione

Il progetto estende il modello di conto bancario attraverso una gerarchia di classi. La classe base raccoglie le operazioni comuni, mentre le sottoclassi rappresentano conti con regole differenti: conto di risparmio con interessi, conto corrente con commissioni sulle operazioni e deposito vincolato con durata e penale per il prelievo anticipato. Il tester prova i diversi comportamenti usando anche riferimenti del tipo della classe base.

## Classi e responsabilità

### `BankAccount.java`

Classe base. Mantiene il saldo, offre costruttori con saldo iniziale opzionale, controlla che depositi e prelievi siano positivi e che il prelievo non superi il saldo. `transfer` trasferisce una somma verso un altro conto eseguendo prelievo e deposito. `toString()` descrive il saldo e `equals` confronta il saldo con quello di un altro conto.

### `SavingsAccount.java`

Specializza `BankAccount` aggiungendo il tasso di interesse. `addInterest()` accredita gli interessi calcolati sul saldo corrente; `toString()` aggiunge il tasso alla descrizione ereditata ed `equals` considera anche il tasso.

### `CheckingAccount.java`

Specializza `BankAccount` contando depositi e prelievi. Definisce tre operazioni gratuite e una commissione per ogni operazione oltre tale soglia. `deductFees()` calcola e addebita le commissioni, quindi azzera il contatore delle operazioni.

### `TimeDepositAccount.java`

Estende `SavingsAccount` aggiungendo il numero di mesi residui del vincolo. `addInterest()` accredita gli interessi e decrementa i mesi rimanenti. `withdraw()` applica la penale prevista quando il vincolo non è terminato, prima di eseguire il prelievo richiesto. La rappresentazione testuale include i mesi residui.

### `AccountTester.java`

Classe di collaudo. Crea un conto base e le tre specializzazioni, quindi richiama operazioni comuni attraverso un riferimento `BankAccount`. In base al tipo concreto esegue anche le prove specifiche: interessi, conteggio e addebito delle commissioni, avanzamento del vincolo e penale.

## Esecuzione

Eseguire `AccountTester`. Il programma crea automaticamente le diverse tipologie di conto e stampa gli stati dopo le operazioni di prova.

## Argomenti trattati

Ereditarietà; specializzazione; overriding; polimorfismo; `super`; `instanceof` e cast; ridefinizione di `toString` ed `equals`; gestione di regole di business differenti.

## Note

Il progetto usa il nome `BankAccountEreditary` nel package e nella cartella. La classe `TimeDepositAccount` applica la penale prevista dal codice prima del prelievo anticipato. Il tester contiene le verifiche dimostrative per i diversi tipi di conto.
