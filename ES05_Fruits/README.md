# Fruits – Gerarchia di frutti e contenitore con peso

## Descrizione

Il progetto rappresenta diversi tipi di frutto attraverso una classe comune e sottoclassi specifiche. I frutti possiedono un peso e possono essere inseriti in un contenitore che accumula il peso complessivo. Il codice introduce anche una gestione dedicata delle condizioni di peso non ammesse tramite un’eccezione personalizzata.

## Classi e responsabilità

### `Fruit.java`

Classe base dei frutti. Conserva il peso e fornisce `getWeight()` per leggerlo; `toString()` restituisce una descrizione comune.

### `Apple.java`

Specializza `Fruit` per rappresentare una mela e personalizza la rappresentazione testuale del frutto.

### `Orange.java`

Specializza `Fruit` per rappresentare un’arancia e personalizza la rappresentazione testuale.

### `Peach.java`

Specializza `Fruit` per rappresentare una pesca e personalizza la rappresentazione testuale.

### `FruitBasket.java`

Rappresenta il contenitore dei frutti. Mantiene la raccolta e calcola il peso complessivo tramite `getWeight()`. `addFruits` gestisce l’inserimento dei frutti e i controlli previsti dal progetto.

### `WeightException.java`

Eccezione dedicata alle condizioni di peso non valide definite dal progetto; permette di distinguere tali situazioni dagli errori generici.

### `FruitsTester.java`

Classe di avvio e collaudo. Crea gli oggetti frutto e il contenitore, prova l’inserimento e mostra i dati e il peso risultante.

## Esecuzione

Eseguire `FruitsTester` per avviare le prove della gerarchia e del contenitore.

## Argomenti trattati

Ereditarietà; polimorfismo; classi specializzate; composizione o aggregazione di oggetti; eccezioni personalizzate; calcolo di valori aggregati.

## Note

Le classi incluse in questa descrizione sono esclusivamente quelle presenti nel progetto `ES05_Fruits`.
