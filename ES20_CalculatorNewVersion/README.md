# Calculator New Version – Calcolatrice con valutazione di espressioni

## Descrizione

Il progetto presenta una versione più evoluta della calcolatrice grafica. L’interfaccia Swing consente di costruire espressioni, calcolarle, correggere l’input, azzerare la schermata e consultare una cronologia dei risultati. La valutazione dell’espressione viene delegata alla libreria esterna exp4j, con un operatore di potenza personalizzato e conversione del risultato in `BigDecimal`.

## Classi e responsabilità

### `MyFrame.java`

Finestra e logica principale della calcolatrice. Crea i pannelli, le etichette e i pulsanti; associa i listener alle azioni. `updateInput` aggiorna l’espressione corrente; `calculateAndShowResult` valuta l’espressione e mostra il risultato o l’errore; `evaluateExpression` costruisce l’espressione exp4j e registra l’operatore di potenza; `deleteOneDigit` elimina l’ultimo carattere; `resetCalculator` azzera lo stato; `appendToHistory` registra i risultati e `showHistory` visualizza la cronologia.

### `CalculatorTester.java`

Classe di avvio. Crea la finestra `MyFrame` e la rende visibile.

## Esecuzione

Prima di eseguire il progetto, configurare correttamente la libreria exp4j nel Build Path di Eclipse. Successivamente eseguire `CalculatorTester` in un ambiente desktop grafico.

## Argomenti trattati

Swing; gestione degli eventi; espressioni matematiche; librerie esterne; exp4j; operatori personalizzati; `BigDecimal`; cronologia dei calcoli; gestione degli errori.

## Note

La libreria exp4j è una dipendenza esterna: il JAR non è incluso nell’archivio originale e il percorso presente nel classpath può riferirsi al computer su cui il progetto è stato sviluppato. Occorre quindi aggiungere il JAR disponibile e aggiornare il Build Path. La potenza è registrata come operatore personalizzato.
