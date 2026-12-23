# Bank Account Classic – Gestione di un conto corrente

## Versione Italiana

### Descrizione

Il progetto modella un singolo conto bancario attraverso una classe che conserva il saldo e un numero identificativo assegnato progressivamente. Sono disponibili operazioni di deposito e prelievo con controlli sugli importi. Un programma a menu consente di provare le operazioni e di applicare al saldo un interesse espresso in percentuale.

### Funzionamento del programma

Eseguire `BankAccountTester`. Dal menu usare `D` seguito da un importo per depositare, `W` seguito da un importo per prelevare, `A` seguito dalla percentuale per applicare gli interessi, `B` per visualizzare il saldo e `Q` per terminare.

### Input richiesti

Comandi del menu e importi per deposito, prelievo o applicazione degli interessi.

### Output prodotti

Saldo aggiornato, esito delle operazioni e informazioni sul conto.

### Classi e responsabilità

### `BankAccount.java`

Classe di dominio che rappresenta il conto. Il costruttore assegna un numero progressivo tramite il contatore statico `lastAssignedNumberr` e inizializza il saldo a zero. `deposit(double)` accetta soltanto importi positivi e incrementa il saldo; `withdraw(double)` accetta importi positivi non superiori al saldo e lo decrementa. I metodi `getBalance()` e `getAccountNumber()` espongono i dati in sola lettura, mentre `toString()` restituisce una descrizione del conto.

### `BankAccountTester.java`

Classe contenente il `main` e l’interfaccia testuale. Crea il conto e ripropone un menu per depositare, prelevare, applicare interessi, visualizzare il saldo o uscire. I metodi privati `deposit`, `withdraw` e `addInterest` leggono l’importo, gestiscono gli input numerici non validi e delegano le modifiche alla classe `BankAccount`.

### Concetti di programmazione applicati

Incapsulamento; campi statici; identificativi progressivi; validazione dei dati; metodi booleani; menu testuale; gestione delle eccezioni di conversione numerica.

### Struttura del progetto

**Progetto Eclipse**

- `ES02_BankAccountClassic`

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
4. Selezionare `ES02_BankAccountClassic` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il progetto contiene una sola tipologia di conto. Il tasso di interesse non è una proprietà persistente della classe: viene calcolato nel tester come percentuale del saldo e accreditato richiamando `deposit`.

---

## English Version

# Bank Account Classic – Bank Account Management

### Description

This project models a single bank account through a class that stores its balance and a sequentially assigned identification number. Deposit and withdrawal operations are available, with amount validation. A menu-driven program lets the user try these operations and apply percentage-based interest to the balance.

### Program operation

Run `BankAccountTester`. Use `D` followed by an amount to deposit, `W` followed by an amount to withdraw, `A` followed by a percentage to apply interest, `B` to display the balance and `Q` to quit.

### Required input

Menu commands and amounts for deposits, withdrawals or interest application.

### Output

Updated balance, operation results and account information.

### Classes and responsibilities

### `BankAccount.java`

Domain class representing the account. The constructor assigns a sequential number using the static `lastAssignedNumberr` counter and initializes the balance to zero. `deposit(double)` accepts only positive amounts and increases the balance; `withdraw(double)` accepts positive amounts that do not exceed the balance and decreases it. `getBalance()` and `getAccountNumber()` expose read-only data, while `toString()` returns an account description.

### `BankAccountTester.java`

Contains `main` and the text-based interface. It creates the account and repeatedly displays a menu for depositing, withdrawing, applying interest, displaying the balance or exiting. The private `deposit`, `withdraw` and `addInterest` methods read the amount, handle invalid numeric input and delegate account updates to `BankAccount`.

### Programming concepts

Encapsulation; static fields; sequential identifiers; data validation; boolean methods; text-based menus; handling numeric conversion exceptions.

### Project structure

**Eclipse project**

- `ES02_BankAccountClassic`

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
4. Select `ES02_BankAccountClassic` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The project contains only one account type. The interest rate is not a persistent property of the class: the tester calculates it as a percentage of the balance and credits it by calling `deposit`.
