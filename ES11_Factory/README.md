# Factory – Prodotti, carrello e sconti generici

## Descrizione

Il progetto rappresenta prodotti appartenenti a categorie differenti e un carrello che ne gestisce l’insieme. La struttura introduce una gerarchia o un contratto comune per i prodotti e un meccanismo generico per calcolare il prezzo scontato, mettendo in evidenza il riuso del comportamento tra categorie.

## Classi e responsabilità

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

## Esecuzione

Eseguire `ShoppingCart` per avviare la dimostrazione dei prodotti e dei relativi sconti.

## Argomenti trattati

Generics; classi base e specializzazioni; interfacce; polimorfismo; prodotti e categorie; calcolo di prezzi e sconti.

## Note

Il nome del progetto è `ES11_Factory`; la classe che avvia le prove si chiama `ShoppingCart`. La descrizione non attribuisce al progetto classi di fabbrica che non sono presenti nei sorgenti.
