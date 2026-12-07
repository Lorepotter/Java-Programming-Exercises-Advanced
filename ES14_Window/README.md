# Window – Prima finestra grafica con Swing

## Descrizione

Il progetto realizza una semplice applicazione grafica desktop con Swing. La finestra viene costruita e configurata in una classe dedicata, mentre una classe di avvio crea l’interfaccia e la rende visibile.

## Classi e responsabilità

### `MyFrame.java`

Classe che estende `JFrame` e costruisce la finestra. Si occupa delle proprietà grafiche, dell’inizializzazione dei componenti e della gestione degli eventi previsti. Implementa `ActionListener` per reagire alle azioni dell’utente.

### `WindowTester.java`

Classe di avvio. Il metodo `main` crea un oggetto `MyFrame` e rende visibile la finestra.

## Esecuzione

Eseguire `WindowTester`. È necessario un ambiente desktop con supporto grafico: l’applicazione Swing non è adatta a un terminale privo di interfaccia grafica.

## Argomenti trattati

Java Swing; `JFrame`; componenti grafici; layout; gestione degli eventi; `ActionListener`; separazione tra finestra e classe di avvio.

## Note

Il comportamento concreto della finestra e dei controlli è quello definito nel sorgente `MyFrame.java`.
