# Books Shop – Filtraggio di una raccolta di libri

## Descrizione

Il progetto modella libri e una raccolta gestita da un componente dedicato. Il filtraggio viene realizzato tramite predicati, così da separare la condizione di selezione dei libri dall’operazione che attraversa la raccolta e restituisce quelli che soddisfano il criterio.

## Classi e responsabilità

### `Book.java`

Classe che rappresenta un libro e ne conserva titolo, autore e prezzo. I metodi getter consentono di leggere i dati, mentre `toString()` restituisce una descrizione del libro.

### `BookPredicative.java`

Interfaccia funzionale che definisce il metodo `test` per stabilire se un libro soddisfa una condizione. Può essere implementata con una classe anonima o con un’espressione lambda.

### `ManagerBooks.java`

Classe responsabile della gestione e del filtraggio della raccolta. `filterBooks` esamina i libri e seleziona quelli per cui il predicato restituisce esito positivo.

### `BooksShopTester.java`

Classe di avvio e collaudo. Crea i libri e la raccolta, definisce criteri di selezione e richiama il filtraggio mostrando i risultati.

## Esecuzione

Eseguire `BooksShopTester` per vedere gli esempi di selezione dei libri.

## Argomenti trattati

Classi di dominio; interfacce funzionali; predicati; espressioni lambda; collezioni; filtraggio e separazione delle responsabilità.

## Note

Le condizioni di filtraggio effettivamente disponibili dipendono dai predicati costruiti nel tester.
