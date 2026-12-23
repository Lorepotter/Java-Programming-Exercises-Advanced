# Factory – Prodotti, carrello e sconti generici

## Versione Italiana

### Descrizione

Il progetto rappresenta prodotti appartenenti a categorie differenti e un carrello che ne gestisce l’insieme. La struttura introduce una gerarchia o un contratto comune per i prodotti e un meccanismo generico per calcolare il prezzo scontato, mettendo in evidenza il riuso del comportamento tra categorie.

### Funzionamento del programma

Eseguire `ShoppingCart` per avviare la dimostrazione dei prodotti e dei relativi sconti.

### Input richiesti

Prodotti e relative categorie e prezzi, definiti nel programma dimostrativo.

### Output prodotti

Dati dei prodotti e prezzi calcolati applicando le regole di sconto.

### Classi e responsabilità

### `GenericsProducts.java`

Classe generica di base per i prodotti. Conserva nome e prezzo, permette di leggerli e aggiornare il prezzo e fornisce una rappresentazione testuale comune.

### `ElectronicProducts.java`

Specializzazione per i prodotti elettronici. Personalizza il comportamento relativo allo sconto tramite `priceWithDiscount` e mantiene i dati specifici della categoria secondo il codice presente.

### `StationeryProducts.java`

Specializzazione per i prodotti di cartoleria. Implementa il calcolo del prezzo scontato previsto per questa categoria e la relativa rappresentazione.

### `Discount.java`

Interfaccia/contratto generico per il calcolo del prezzo con sconto, esposto tramite `priceWithDiscount`. Definisce il comportamento richiesto alle categorie che lo applicano.

### `ShoppingCart.java`

Classe che contiene il `main` e le prove del carrello. Crea prodotti delle categorie previste, ne mostra i prezzi e richiama il calcolo degli sconti per illustrare il comportamento del sistema.

### Concetti di programmazione applicati

Generics; classi base e specializzazioni; interfacce; polimorfismo; prodotti e categorie; calcolo di prezzi e sconti.

### Struttura del progetto

**Progetto Eclipse**

- `ES11_Factory`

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
4. Selezionare `ES11_Factory` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il nome del progetto è `ES11_Factory`; la classe che avvia le prove si chiama `ShoppingCart`. La descrizione non attribuisce al progetto classi di fabbrica che non sono presenti nei sorgenti.

---

## English Version

# Factory – Products, Shopping Cart and Generic Discounts

### Description

This project represents products belonging to different categories and a shopping cart that manages them. The structure introduces a common hierarchy or contract for products and a generic mechanism for calculating discounted prices, highlighting behaviour reuse across categories.

### Program operation

Run `ShoppingCart` to start the demonstration of products and their discounts.

### Required input

Products, categories and prices defined in the demonstration program.

### Output

Product data and prices calculated by applying the discount rules.

### Classes and responsibilities

### `GenericsProducts.java`

Generic base class for products. It stores the name and price, allows them to be read and updated, and provides a common textual representation.

### `ElectronicProducts.java`

Specialization for electronic products. It customizes discount behaviour through `priceWithDiscount` and maintains category-specific data according to the included code.

### `StationeryProducts.java`

Specialization for stationery products. It implements the discounted-price calculation defined for this category and its corresponding representation.

### `Discount.java`

Generic interface/contract for calculating a discounted price, exposed through `priceWithDiscount`. It defines the behaviour required of categories that apply discounts.

### `ShoppingCart.java`

Contains `main` and the shopping-cart demonstrations. It creates products from the supported categories, displays their prices and invokes the discount calculations to illustrate the system's behaviour.

### Programming concepts

Generics; base classes and specializations; interfaces; polymorphism; products and categories; price and discount calculations.

### Project structure

**Eclipse project**

- `ES11_Factory`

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
4. Select `ES11_Factory` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The project is named `ES11_Factory`; the class that starts the demonstrations is `ShoppingCart`. This description does not attribute factory classes to the project when they are not present in the source files.
