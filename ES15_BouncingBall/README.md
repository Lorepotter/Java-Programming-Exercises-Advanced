# Bouncing Ball – Animazione di una pallina

## Descrizione

Il progetto realizza un’animazione grafica in cui una pallina si muove all’interno di un pannello. La posizione viene aggiornata periodicamente e il pannello viene ridisegnato per rappresentare il movimento. La finestra Swing ospita il pannello e avvia il timer dell’animazione.

## Classi e responsabilità

### `Ball.java`

Classe che rappresenta la pallina e ne gestisce la forma e il movimento. `getShape()` restituisce la figura da disegnare; `move()` aggiorna la posizione secondo la logica implementata.

### `JBallPanel.java`

Pannello Swing dedicato al disegno della pallina. `paintComponent` disegna la forma; `updateBallPosition()` aggiorna lo stato della pallina e richiede il ridisegno del pannello.

### `MyFrame.java`

Classe della finestra principale. Configura l’interfaccia, ospita il pannello e avvia l’animazione tramite un timer; gestisce gli eventi previsti.

### `WindowFrameTester.java`

Classe di avvio. Crea la finestra `MyFrame` e la rende visibile.

## Esecuzione

Eseguire `WindowFrameTester` in un ambiente grafico. La finestra avvia la visualizzazione dell’animazione.

## Argomenti trattati

Swing; disegno personalizzato; `paintComponent`; forme geometriche; timer; aggiornamento periodico dello stato; animazione grafica.

## Note

Il timer Swing coordina gli aggiornamenti dell’interfaccia; la velocità e i limiti del movimento dipendono dai valori impostati nelle classi del progetto.
