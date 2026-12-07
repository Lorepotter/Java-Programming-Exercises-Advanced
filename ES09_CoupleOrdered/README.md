# Couple Ordered – Coppia generica ordinabile

## Descrizione

Il progetto realizza una coppia generica nella quale i due elementi sono confrontabili. Oltre a esporre e modificare i componenti, la classe offre un’operazione che dispone la coppia secondo l’ordine naturale definito dal tipo degli elementi.

## Classi e responsabilità

### `CoupleOrdered.java`

Classe generica che conserva due elementi confrontabili. Fornisce `getFirst()` e `getSecond()`, i metodi `setFirst()` e `setSecond()` per aggiornare i valori, `orderCouple()` per disporli in ordine e `toString()` per visualizzare la coppia.

### `CoupleOrderedTester.java`

Classe di avvio e collaudo. Crea coppie, prova la modifica dei componenti e richiama l’ordinamento per mostrare il risultato.

## Esecuzione

Eseguire `CoupleOrderedTester`.

## Argomenti trattati

Generics; vincoli di tipo; `Comparable`; confronto e ordinamento; mutabilità degli oggetti; incapsulamento.

## Note

L’ordinamento si basa sull’ordine naturale fornito da `compareTo` dagli elementi utilizzati.
