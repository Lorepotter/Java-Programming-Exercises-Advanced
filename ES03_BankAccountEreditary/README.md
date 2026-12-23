# Bank Account Ereditary – Ereditarietà e specializzazione dei conti

## Versione Italiana

### Descrizione

Il progetto estende il modello di conto bancario attraverso una gerarchia di classi. La classe base raccoglie le operazioni comuni, mentre le sottoclassi rappresentano conti con regole differenti: conto di risparmio con interessi, conto corrente con commissioni sulle operazioni e deposito vincolato con durata e penale per il prelievo anticipato. Il tester prova i diversi comportamenti usando anche riferimenti del tipo della classe base.

### Funzionamento del programma

Eseguire `AccountTester`. Il programma crea automaticamente le diverse tipologie di conto e stampa gli stati dopo le operazioni di prova.

### Input richiesti

Non è richiesto input interattivo: il tester crea gli account e applica le operazioni dimostrative.

### Output prodotti

Stati dei diversi account e risultati delle operazioni di deposito, prelievo, interessi e commissioni.

### Classi e responsabilità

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

### Concetti di programmazione applicati

Ereditarietà; specializzazione; overriding; polimorfismo; `super`; `instanceof` e cast; ridefinizione di `toString` ed `equals`; gestione di regole di business differenti.

### Struttura del progetto

**Progetto Eclipse**

- `ES03_BankAccountEreditary`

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
4. Selezionare `ES03_BankAccountEreditary` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il progetto usa il nome `BankAccountEreditary` nel package e nella cartella. La classe `TimeDepositAccount` applica la penale prevista dal codice prima del prelievo anticipato. Il tester contiene le verifiche dimostrative per i diversi tipi di conto.

---

## English Version

# Bank Account Ereditary – Inheritance and Account Specialization

### Description

This project extends the bank account model through a class hierarchy. The base class contains the common operations, while subclasses represent accounts with different rules: a savings account with interest, a checking account with transaction fees and a time-deposit account with a fixed term and an early-withdrawal penalty. The tester exercises the different behaviours, including through references of the base-class type.

### Program operation

Run `AccountTester`. The program automatically creates the different account types and prints their states after the demonstration operations.

### Required input

No interactive input is required: the tester creates the accounts and performs the demonstration operations.

### Output

The states of the different accounts and the results of deposits, withdrawals, interest and fees.

### Classes and responsibilities

### `BankAccount.java`

Base class. It stores the balance, provides constructors with an optional initial balance, and checks that deposits and withdrawals are positive and that a withdrawal does not exceed the balance. `transfer` moves an amount to another account by performing a withdrawal and a deposit. `toString()` describes the balance, while `equals` compares it with the balance of another account.

### `SavingsAccount.java`

Specializes `BankAccount` by adding an interest rate. `addInterest()` credits interest calculated on the current balance; `toString()` adds the rate to the inherited description, and `equals` also considers the interest rate.

### `CheckingAccount.java`

Specializes `BankAccount` by counting deposits and withdrawals. It defines three free transactions and charges a fee for each transaction above that threshold. `deductFees()` calculates and charges the fees, then resets the transaction counter.

### `TimeDepositAccount.java`

Extends `SavingsAccount` by adding the number of months remaining in the fixed term. `addInterest()` credits interest and decreases the remaining months. `withdraw()` applies the specified penalty when the term has not expired, before performing the requested withdrawal. Its string representation includes the remaining months.

### `AccountTester.java`

Demonstration class. It creates a base account and the three specialized accounts, then invokes common operations through a `BankAccount` reference. It also performs type-specific demonstrations: interest, transaction counting and fees, term progression and the penalty.

### Programming concepts

Inheritance; specialization; method overriding; polymorphism; `super`; `instanceof` and casting; overriding `toString` and `equals`; different business rules.

### Project structure

**Eclipse project**

- `ES03_BankAccountEreditary`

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
4. Select `ES03_BankAccountEreditary` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The project uses the name `BankAccountEreditary` in its package and folder. `TimeDepositAccount` applies the penalty defined in the code before an early withdrawal. The tester contains demonstrations for the different account types.
