# Couple Mixed – Coppia generica con elementi di tipo diverso

## Descrizione

Il progetto estende il concetto di coppia generica permettendo di memorizzare due elementi che possono appartenere a tipi differenti. La classe espone i due valori e mette a disposizione un controllo per verificare se i due componenti appartengono alla stessa classe.

## Classi e responsabilità

### `CoupleMixed.java`

Classe generica con due parametri di tipo indipendenti, uno per il primo elemento e uno per il secondo. `getFirst()` e `getSecond()` restituiscono i componenti; `checkOmogenity()` verifica l’omogeneità dei tipi secondo il controllo implementato; `toString()` descrive la coppia.

### `CoupleMixedTester.java`

Classe di avvio e collaudo. Crea coppie con elementi dello stesso tipo e con elementi di tipo differente, quindi mostra i valori e il risultato del controllo di omogeneità.

## Esecuzione

Eseguire `CoupleMixedTester` per osservare gli esempi di coppie omogenee ed eterogenee.

## Argomenti trattati

Generics con più parametri di tipo; tipi diversi nella stessa struttura; introspezione del tipo a runtime; `getClass`; rappresentazione testuale.

## Note

Il controllo di omogeneità è quello implementato nel codice del progetto e non costituisce un vincolo statico imposto dal compilatore.
