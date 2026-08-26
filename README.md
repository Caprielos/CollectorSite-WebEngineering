# CollectorSite

CollectorSite è un'applicazione web sviluppata come progetto universitario per il corso di Web Engineering dell'Università degli Studi dell'Aquila.

L'applicazione consente di organizzare collezioni musicali e di gestire dischi, tracce, artisti e case discografiche. Le collezioni possono essere pubbliche, private o condivise con altri utenti.

## Funzionalità

- registrazione, login e profilo utente;
- creazione e consultazione di collezioni musicali;
- gestione di dischi, tracce, artisti e case discografiche;
- collezioni pubbliche, private e condivise;
- ricerca di utenti, artisti, dischi e collezioni;
- caricamento di copertine e altri file associati ai dischi;
- statistiche sulle collezioni più consultate.

## Tecnologie

- Java 8
- Java Servlet API
- FreeMarker
- MySQL/MariaDB
- Maven
- HTML, CSS e JavaScript
- jQuery e AJAX
- Bulma CSS

## Struttura

- `collectorsite/`: applicazione Java e file Maven;
- `docs/collectorsite.sql`: schema del database e dati di riferimento;
- `docs/class-diagram.svg`: diagramma delle classi;
- `docs/collectorsite.drawio`: sorgente modificabile dei diagrammi.

## Avvio in locale

Requisiti: JDK 8 o successivo, Maven, MySQL/MariaDB e Apache Tomcat 9.

1. Creare il database:

   ```bash
   mysql -u root -p < docs/collectorsite.sql
   ```

2. Configurare utente e password del database nel file `collectorsite/src/main/webapp/META-INF/context.xml`.

3. Compilare l'applicazione:

   ```bash
   cd collectorsite
   mvn clean package
   ```

4. Distribuire il file WAR generato nella cartella `target/` su Tomcat 9.

La cartella per i file caricati viene creata automaticamente all'interno dell'applicazione distribuita.

## Note

Il repository contiene una copia ripulita del progetto didattico: sono stati esclusi account, email, password e file usati durante le prove. La configurazione del database presente nel repository è solo un esempio per l'esecuzione locale.

## Autori

Progetto di gruppo realizzato da:

- [Gabriele Di Egidio](https://github.com/Caprielos)
- [Stefano Di Dionisio](https://github.com/steffno)
- [Stefano Fattore](https://github.com/Mastro-Gibbs)
