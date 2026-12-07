# Couple – Coppia generica di elementi confrontabili

## Descrizione

Il progetto introduce una classe generica che contiene due elementi dello stesso tipo. La classe consente di accedere ai due valori, invertirne l’ordine e determinare il minore sfruttando il contratto `Comparable` del tipo utilizzato.

## Classi e responsabilità

### `Couple.java`

Classe generica che memorizza due elementi dello stesso tipo. I metodi `getFirst()` e `getSecond()` restituiscono i componenti; `reverse()` crea/restituisce la coppia con ordine invertito; `minor()` confronta i due elementi tramite `compareTo` e restituisce quello minore; `toString()` produce una rappresentazione testuale.

### `CoupleTester.java`

Classe di avvio e collaudo. Istanzia coppie con tipi compatibili con il confronto richiesto e prova accesso, inversione, visualizzazione e individuazione dell’elemento minore.

## Esecuzione

Eseguire `CoupleTester` per visualizzare le prove sulla coppia.

## Argomenti trattati

Generics; parametri di tipo; vincoli sui tipi; interfaccia `Comparable`; confronto di oggetti; metodi che restituiscono oggetti generici.

## Note

Il confronto è possibile per i tipi che soddisfano il vincolo `Comparable` previsto dalla dichiarazione della classe.
