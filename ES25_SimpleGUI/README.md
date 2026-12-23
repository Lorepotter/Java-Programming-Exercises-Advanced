# SimpleGUI – Interfaccia grafica con Java Swing

## Descrizione

Il progetto realizza una semplice interfaccia grafica con **Java Swing**. La finestra contiene un campo di testo nella parte superiore e, nella parte centrale, un pulsante e un'etichetta. Quando l'utente preme il pulsante, il testo inserito viene copiato nell'etichetta.

## Classi e responsabilità

### `SimpleGUI.java`

Estende `JFrame` e realizza la finestra principale. Imposta titolo, dimensioni, layout e comportamento di chiusura. Crea due `JPanel` con layout `FlowLayout`, un `JTextField`, un `JButton` e una `JLabel`. Registra un `ActionListener` sul pulsante: nel metodo `actionPerformed` il testo del campo viene assegnato all'etichetta tramite `setText`. La classe dichiara inoltre `serialVersionUID`, ereditando la serializzabilità da `JFrame`.

### `Main.java`

Contiene il metodo `main` e avvia l'applicazione creando un'istanza di `SimpleGUI`. La costruzione della finestra ne completa l'inizializzazione e la rende visibile.

## Esecuzione

Eseguire la classe `Main` come **Java Application** in Eclipse, in un ambiente desktop con supporto grafico. Inserire un testo nel campo superiore e premere **Premimi!**: il contenuto verrà visualizzato nell'etichetta accanto al pulsante.

## Argomenti trattati

Java Swing; `JFrame`; `JPanel`; `JLabel`; `JTextField`; `JButton`; `BorderLayout`; `FlowLayout`; gestione degli eventi; `ActionListener`; `ActionEvent`; metodo `actionPerformed`; serializzazione e `serialVersionUID`.

## Note

Il progetto utilizza esclusivamente le librerie standard incluse in Java. L'interfaccia è semplice e dimostrativa: il testo viene trasferito all'etichetta in risposta all'evento di pressione del pulsante.

---

## English Version

# SimpleGUI – Graphical User Interface with Java Swing

## Description

This project creates a simple graphical user interface using **Java Swing**. The window contains a text field at the top and, in the central area, a button and a label. When the user presses the button, the text entered in the field is copied into the label.

## Classes and responsibilities

### `SimpleGUI.java`

Extends `JFrame` and implements the main window. It sets the title, size, layout and close operation. It creates two `JPanel` containers using `FlowLayout`, a `JTextField`, a `JButton` and a `JLabel`. An `ActionListener` is registered on the button: its `actionPerformed` method assigns the text field's content to the label by calling `setText`. The class also declares `serialVersionUID`, inherited serialization support coming from `JFrame`.

### `Main.java`

Contains the `main` method and starts the application by creating an instance of `SimpleGUI`. Constructing the window completes its initialization and makes it visible.

## Execution

Run the `Main` class as a **Java Application** in Eclipse, in a desktop environment with graphical support. Enter text in the field at the top and press **Premimi!**: the content will appear in the label next to the button.

## Topics covered

Java Swing; `JFrame`; `JPanel`; `JLabel`; `JTextField`; `JButton`; `BorderLayout`; `FlowLayout`; event handling; `ActionListener`; `ActionEvent`; the `actionPerformed` method; serialization and `serialVersionUID`.

## Notes

The project uses only the standard libraries included with Java. The interface is a simple demonstration: the text is transferred to the label in response to the button-press event.
