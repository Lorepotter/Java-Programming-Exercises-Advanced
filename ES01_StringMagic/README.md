# String Magic – Manipolazione delle stringhe

## Descrizione

Il progetto realizza una piccola classe per eseguire operazioni su una stringa memorizzata nell’oggetto: inversione dell’ordine dei caratteri, mascheramento delle vocali e conteggio delle occorrenze di un carattere specifico. L’applicazione è un esempio di incapsulamento dei dati e di separazione tra logica di elaborazione e interazione con l’utente.

## Classi e responsabilità

### `StringMagic.java`

Classe che rappresenta la stringa da elaborare. Il costruttore riceve il testo e lo memorizza nel campo privato `baseString`. `reverse()` costruisce e restituisce la stringa con i caratteri in ordine inverso; `maskVowel()` sostituisce le vocali, senza distinzione tra maiuscole e minuscole, con `*`; `freq(char)` conta le occorrenze del carattere indicato; `toString()` restituisce la stringa originale.

### `StringMagicTester.java`

Classe di avvio e collaudo. Mostra le istruzioni, acquisisce da tastiera la frase e il carattere da cercare tramite `Scanner`, crea un oggetto `StringMagic` e richiama i suoi metodi visualizzando i risultati. Contiene quindi la gestione dell’interazione e non implementa direttamente gli algoritmi di manipolazione.

## Esecuzione

Eseguire `StringMagicTester` come applicazione Java. Inserire una parola o una frase quando richiesto e, successivamente, il carattere di cui si vuole calcolare la frequenza.

## Argomenti trattati

Classi e oggetti; incapsulamento; campi e costruttori; metodi che restituiscono valori; elaborazione delle stringhe; espressioni regolari per il riconoscimento delle vocali; input da console con Scanner.

## Note

Il conteggio effettuato da `freq` distingue tra maiuscole e minuscole: ad esempio, `a` e `A` sono caratteri diversi. Il mascheramento delle vocali, invece, usa il flag case-insensitive e sostituisce sia le vocali minuscole sia quelle maiuscole.
