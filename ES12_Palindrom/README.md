# Palindrom – Verifica di parole palindrome con predicato

## Descrizione

Il progetto verifica se una parola è palindroma, cioè se può essere letta nello stesso modo da sinistra a destra e da destra a sinistra. La condizione di verifica è incapsulata in un predicato, che viene utilizzato dal programma di prova.

## Classi e responsabilità

### `PalindromPredicative.java`

Interfaccia funzionale che dichiara `isPalindrom`, il metodo che determina se la parola ricevuta soddisfa la condizione di palindromia.

### `PalindromWordsTester.java`

Classe di avvio e collaudo. Prepara le parole da verificare, definisce il predicato tramite l’implementazione prevista nel codice e stampa l’esito del controllo.

## Esecuzione

Eseguire `PalindromWordsTester` per visualizzare gli esiti delle verifiche.

## Argomenti trattati

Interfacce funzionali; predicati; espressioni lambda; elaborazione di stringhe; confronto tra sequenze di caratteri.

## Note

La verifica segue esattamente i criteri implementati nel predicato del progetto; non si devono presumere normalizzazioni aggiuntive di spazi, punteggiatura o maiuscole se non presenti nel codice.
