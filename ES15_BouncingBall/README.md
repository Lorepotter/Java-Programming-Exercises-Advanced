# Bouncing Ball – Animazione di una pallina

## Versione Italiana

### Descrizione

Il progetto realizza un’animazione grafica in cui una pallina si muove all’interno di un pannello. La posizione viene aggiornata periodicamente e il pannello viene ridisegnato per rappresentare il movimento. La finestra Swing ospita il pannello e avvia il timer dell’animazione.

### Funzionamento del programma

Eseguire `WindowFrameTester` in un ambiente grafico. La finestra avvia la visualizzazione dell’animazione.

### Input richiesti

Non è richiesto input interattivo: l'animazione viene avviata dal programma.

### Output prodotti

Finestra grafica con la pallina in movimento.

### Classi e responsabilità

### `Ball.java`

Classe che rappresenta la pallina e ne gestisce la forma e il movimento. `getShape()` restituisce la figura da disegnare; `move()` aggiorna la posizione secondo la logica implementata.

### `JBallPanel.java`

Pannello Swing dedicato al disegno della pallina. `paintComponent` disegna la forma; `updateBallPosition()` aggiorna lo stato della pallina e richiede il ridisegno del pannello.

### `MyFrame.java`

Classe della finestra principale. Configura l’interfaccia, ospita il pannello e avvia l’animazione tramite un timer; gestisce gli eventi previsti.

### `WindowFrameTester.java`

Classe di avvio. Crea la finestra `MyFrame` e la rende visibile.

### Concetti di programmazione applicati

Swing; disegno personalizzato; `paintComponent`; forme geometriche; timer; aggiornamento periodico dello stato; animazione grafica.

### Struttura del progetto

**Progetto Eclipse**

- `ES15_BouncingBall`

**File e cartelle principali**

- `src/` – codice sorgente Java del progetto.
- `.project` e `.classpath` – file di configurazione Eclipse, se presenti.
- `.settings/` – impostazioni del progetto Eclipse, se presenti.
- `bin/` e i file `.class` compilati sono generati durante la compilazione e non costituiscono il codice sorgente.

### Dipendenze e librerie

- Il progetto utilizza Java Swing, incluso nella piattaforma Java.
- Non sono richieste altre librerie esterne, salvo quanto indicato sopra.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository.
4. Selezionare `ES15_BouncingBall` e completare l'importazione.

### Compilazione ed esecuzione

1. Verificare che sia configurato un JDK compatibile con la versione Java del progetto.
2. Aprire la cartella `src` e individuare la classe di avvio indicata nella sezione **Funzionamento del programma**.
3. Fare clic destro sulla classe di avvio e selezionare **Run As → Java Application**.

### Note

Il timer Swing coordina gli aggiornamenti dell’interfaccia; la velocità e i limiti del movimento dipendono dai valori impostati nelle classi del progetto.

---

## English Version

# Bouncing Ball – Ball Animation

### Description

This project creates a graphical animation in which a ball moves inside a panel. Its position is updated periodically and the panel is repainted to display the movement. The Swing window hosts the panel and starts the animation timer.

### Program operation

Run `WindowFrameTester` in a graphical environment. The window starts displaying the animation.

### Required input

No interactive input is required: the animation is started by the application.

### Output

A graphical window showing the moving ball.

### Classes and responsibilities

### `Ball.java`

Represents the ball and manages its shape and movement. `getShape()` returns the shape to be drawn; `move()` updates its position according to the implemented logic.

### `JBallPanel.java`

Swing panel dedicated to drawing the ball. `paintComponent` draws the shape; `updateBallPosition()` updates the ball state and requests that the panel be repainted.

### `MyFrame.java`

Main window class. It configures the interface, hosts the panel and starts the animation using a timer; it also handles the events defined by the project.

### `WindowFrameTester.java`

Entry-point class. It creates the `MyFrame` window and makes it visible.

### Programming concepts

Swing; custom drawing; `paintComponent`; geometric shapes; timers; periodic state updates; graphical animation.

### Project structure

**Eclipse project**

- `ES15_BouncingBall`

**Main files and folders**

- `src/` – the project's Java source code.
- `.project` and `.classpath` – Eclipse configuration files, where present.
- `.settings/` – Eclipse project settings, where present.
- `bin/` and compiled `.class` files are generated during compilation and are not source files.

### Dependencies and libraries

- The project uses Java Swing, which is included in the Java platform.
- No other external libraries are required, except as noted above.

### Development environment

- Language: Java.
- IDE: Eclipse.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the repository's root folder.
4. Select `ES15_BouncingBall` and complete the import.

### Building and running

1. Make sure a JDK compatible with the project's Java version is configured.
2. Open the `src` folder and locate the entry-point class described in **Program operation**.
3. Right-click the entry-point class and select **Run As → Java Application**.

### Notes

The Swing timer coordinates interface updates; movement speed and boundaries depend on the values configured in the project classes.
