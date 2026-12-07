# Calculator Old Version – Calcolatrice grafica Swing

## Descrizione

Il progetto realizza una calcolatrice desktop tramite Swing. L’utente compone un’espressione usando i pulsanti della finestra e può richiedere il calcolo, cancellare l’input o eliminare l’ultimo carattere. La logica di gestione dell’espressione e del risultato è contenuta nella classe della finestra.

## Classi e responsabilità

### `MyFrame.java`

Finestra principale della calcolatrice. Costruisce display, area dei pulsanti e messaggi di errore; associa gli `ActionListener` ai pulsanti. Gestisce l’input e lo stato dell’espressione, riconosce numeri e operatori, aggiorna le etichette, elimina l’ultima cifra, azzera i valori e calcola il risultato usando la logica implementata nella classe.

### `CalculatorTester.java`

Classe di avvio. Crea `MyFrame` e rende visibile la finestra.

## Esecuzione

Eseguire `CalculatorTester` in un ambiente desktop grafico. Utilizzare i pulsanti della finestra per comporre un’espressione e richiederne il calcolo.

## Argomenti trattati

Swing; interfacce grafiche; eventi e `ActionListener`; gestione dello stato dell’input; validazione di operatori e numeri; calcolo numerico con classi `BigInteger` e `BigDecimal`.

## Note

Questa è la versione precedente della calcolatrice, distinta dal progetto `ES20_CalculatorNewVersion`. Le funzionalità effettive sono quelle implementate nel sorgente di questa cartella.
