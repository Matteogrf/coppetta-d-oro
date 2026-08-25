# Coppetta d'Oro — ProgettoCiclismo

Applicazione desktop Java per la gestione di gare ciclistiche giovanili: importazione degli iscritti da file Excel, suddivisione in batterie, assegnazione dei pettorali, registrazione dell'ordine di arrivo e stampa in PDF di liste di partenza, classifiche individuali e punteggi di squadra.

Nasce come strumento gestionale per le società organizzatrici — è in uso per la **Coppetta d'Oro** — e funziona interamente in locale, senza necessità di connessione: i dati risiedono in un singolo database SQLite affiancato all'applicazione.

## Funzionalità

- **Importazione iscritti da Excel** — lettura del file di iscrizione, con riconoscimento delle colonne per nome dell'intestazione; da un unico foglio vengono creati gara, società, atleti e iscrizioni.
- **Gestione batterie** — suddivisione dei partecipanti di una categoria in più batterie, con possibilità di spostare manualmente un atleta da una batteria all'altra.
- **Assegnazione pettorali** — numerazione progressiva automatica a partire da un numero iniziale, per categoria e batteria, oppure inserimento manuale del singolo numero direttamente in tabella.
- **Ordine di arrivo** — inserimento rapido dei pettorali nell'ordine di transito sul traguardo, con controllo di appartenenza alla batteria.
- **Classifiche e punteggi** — classifica individuale e attribuzione dei punteggi di squadra a partire dai piazzamenti.
- **Stampe PDF** — liste di partenza ordinate per pettorale, ordine di arrivo, classifiche e riepiloghi per società.
- **Gestione riserve** — gli atleti marcati come riserva vengono importati ma tenuti fuori dagli elenchi dei partenti.

## Stack tecnico

| Componente | Tecnologia |
|---|---|
| Linguaggio | Java SE |
| Interfaccia | Swing (`JTable` con table model dedicati) |
| Persistenza | SQLite, pattern DAO |
| Lettura Excel | JExcelAPI (`jxl`), formato `.xls` |
| Generazione PDF | iText 5.1.1 |
| Test | JUnit |
| Build | Progetto NetBeans con Ant (`build.xml`, `nbproject/`) |

## Struttura del progetto

```
build.xml                      # build Ant (importa nbproject/build-impl.xml)
lib/                           # dipendenze incluse nel repository
nbproject/                     # configurazione del progetto NetBeans
src/progettociclismo/
├── ProgettoCiclismo.java      # main
├── AtletaInGara.java          # iscrizione: atleta + gara + pettorale, batteria, posizione
├── CiclistaBean.java          # anagrafica atleta (codice FCI/UCI, codice fiscale, ...)
├── GaraBean.java              # gara e relativi partecipanti
├── SquadraBean.java           # società sportiva
├── PunteggiSquadra.java       # calcolo punteggi per società
├── PartentiSquadra.java       # riepilogo partenti per società
├── PDFCreator.java            # generazione di tutte le stampe
├── MyLogger.java              # logging degli errori applicativi
├── XLSParser/
│   └── Parser.java            # importazione del file Excel degli iscritti
├── db/
│   ├── DBManager.java         # connessione SQLite e gestione transazioni
│   ├── *DAO.java              # accesso ai dati (gare, ciclisti, squadre, iscrizioni)
│   └── T*.java                # definizione tabelle e query SQL
└── gui/
    ├── MainPanel.java         # finestra principale e azioni
    ├── CenterPanel.java       # schede "Iscritti" e "Batterie e Classifiche"
    ├── Pannello*.java         # pannelli gara, iscritti, batterie
    ├── *TableModel.java       # modelli tabella editabili
    └── *Dialog.java           # finestre di creazione batterie, modifica, ordine di arrivo
```

Il database `ciclisti.db` viene creato nella cartella di lavoro dell'applicazione al primo avvio. **Non è incluso nel repository**: contiene dati personali degli atleti e resta sul computer di chi gestisce la gara.

## Compilazione ed esecuzione

Il progetto è un `Java Application` NetBeans con build Ant. Tutte le librerie di terze parti sono incluse in `lib/` e vengono risolte con percorsi relativi (`lib/nblibraries.properties`): non serve installare o configurare nulla, il progetto compila appena clonato.

```bash
git clone https://github.com/Matteogrf/coppetta-d-oro.git
cd coppetta-d-oro

# da riga di comando:
ant clean jar
java -jar dist/ProgettoCiclismo.jar

# da NetBeans: Open Project → Run
```

Requisiti: JDK 8 o superiore e Ant per la build da terminale. Build verificata con OpenJDK 21 e Ant 1.10.

Il jar prodotto in `dist/` è autonomo: `copylibs` vi affianca la cartella `dist/lib` con le dipendenze, quindi per distribuirlo va copiata l'intera cartella `dist`.

## Formato del file Excel degli iscritti

L'importazione cerca le colonne **per nome dell'intestazione**, in qualsiasi posizione del primo foglio; i dati vengono letti a partire dalla terza riga. Sono richieste tutte le colonne seguenti — se una manca, l'importazione si interrompe con un messaggio di errore:

`IdGara` · `NomeGara` · `CodiceFCI` · `Categoria` · `CodiceUci` · `NomeSocieta` · `CodiceSocieta` · `CodiceFiscale` · `Sesso` · `DataNascita` · `Note` · `Cognome` · `Nome` · `Riserva`

Nella colonna `Riserva` il valore `si` marca l'atleta come riserva. Eventuali colonne aggiuntive vengono ignorate.

## Limitazioni note

- **Il pettorale non è importabile da Excel**: all'importazione ogni iscrizione parte con pettorale 0, batteria 1 e posizione 0. I numeri si assegnano dall'applicazione, con il pulsante *Assegna Pettorali* o modificando la cella in tabella.
- **Nessuna esportazione in Excel o CSV**: l'unico output su file è il PDF. Per estrazioni tabellari si può copiare la selezione dalla tabella (Ctrl+A / Ctrl+C) e incollarla in un foglio di calcolo, oppure interrogare direttamente `ciclisti.db`.
- Il formato Excel supportato è il vecchio `.xls`; i file `.xlsx` vanno convertiti prima dell'importazione.
- Applicazione monoutente: il database non è pensato per accessi concorrenti.

## Trattamento dei dati personali

Il programma gestisce anagrafiche di atleti, in larga parte minorenni: nome, cognome, data di nascita, codice fiscale, codice FCI e società di appartenenza. Il database e i file Excel di iscrizione non vanno pubblicati né condivisi al di fuori dell'organizzazione della gara. Chi installa il programma è titolare del trattamento di quei dati.

## Librerie di terze parti

| Libreria | Licenza |
|---|---|
| [iText](https://github.com/itext/itextpdf) 5.1.1 | AGPL-3.0 (con licenza commerciale alternativa) |
| [JExcelAPI](https://jexcelapi.sourceforge.net/) (`jxl`) | LGPL-2.1 |
| SQLite JDBC (`sqlitejdbc-v056`) | Apache-2.0 |
| [JUnit](https://junit.org/) | EPL / CPL |

## Licenza

Distribuito sotto **GNU Affero General Public License v3.0** — vedi [LICENSE](LICENSE).

La scelta è vincolata da iText 5, incluso nel progetto e rilasciato sotto AGPL: qualsiasi opera derivata da questo programma deve restare aperta con la stessa licenza. Se il programma viene reso accessibile a utenti remoti attraverso una rete, a quegli utenti va offerto il codice sorgente della versione in esecuzione (art. 13).

Copyright (C) 2026 Matteo Groff
