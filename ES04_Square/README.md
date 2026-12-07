# Square – Specializzazione della classe Rectangle

## Descrizione

Il progetto definisce un quadrato come specializzazione di `java.awt.Rectangle`. Il costruttore riceve le coordinate del centro e la lunghezza del lato, calcolando la posizione del rettangolo in modo che il quadrato risulti centrato. La classe mantiene la proprietà fondamentale per cui larghezza e altezza devono coincidere.

## Classi e responsabilità

### `Square.java`

Estende `Rectangle` e rappresenta un quadrato. Il costruttore posiziona il quadrato a partire dal centro e dal lato; `setSize(int)` imposta entrambe le dimensioni allo stesso valore; `setSize(int,int)` rifiuta dimensioni diverse lanciando `IllegalArgumentException`. `getArea()` calcola l’area e `toString()` restituisce lato e coordinate. È inoltre presente `equals` per confrontare posizione e larghezza.

### `SquareTester.java`

Classe di avvio e collaudo. Acquisisce da tastiera le dimensioni dei quadrati, crea gli oggetti, verifica l’impostazione delle dimensioni e mostra i risultati dei calcoli e dei confronti.

## Esecuzione

Eseguire `SquareTester` e seguire le richieste a console per inserire le dimensioni dei quadrati.

## Argomenti trattati

Ereditarietà da una classe della libreria standard; ridefinizione e sovraccarico dei metodi; invarianti di una classe; eccezioni; geometria di base.

## Note

La classe dipende da `java.awt.Rectangle`, incluso nella piattaforma Java. Il metodo `equals` presente nel progetto effettua un cast diretto dell’argomento: è quindi opportuno passargli un oggetto `Square`.
