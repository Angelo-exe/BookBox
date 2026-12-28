
<p align="center">
  <img src="src/main/webapp/img/bookbox_1024.png" alt="BookBox Logo" width="250">
</p>


<p align="center">
  E-commerce universitario per la vendita di libri online
</p>

## ✨ Funzionalità principali

### 👤 Area utente

- Registrazione e autenticazione.
- Navigazione del catalogo dei libri.
- Ricerca dei libri.
- Consultazione dei libri suddivisi per genere.
- Visualizzazione delle novità editoriali.
- Sezione dedicata alle offerte e ai libri scontati.
- Classifica dei **Top 10 libri**.
- Sezione dedicata ai libri consigliati.
- Gestione del carrello anche per gli utenti non autenticati.
- Conferma e gestione degli acquisti.
- Profilo personale e modifica dei propri dati.
- Consultazione dello storico degli ordini.

### 🛠️ Area amministratore

- Dashboard amministrativa.
- Inserimento, modifica ed eliminazione dei libri.
- Gestione degli utenti.
- Consultazione degli ordini.
- Visualizzazione dei dettagli degli ordini.
- Gestione dei messaggi ricevuti dagli utenti.

### 💡 Altre caratteristiche

- Interfaccia responsive.
- Validazione dei form lato client e server.
- Utilizzo di JavaScript per la manipolazione dinamica del DOM.
- Comunicazione asincrona AJAX con scambio di dati JSON.
- Gestione delle sessioni HTTP.
- Password memorizzate in forma protetta.
- Comunicazione HTTPS tramite Apache Tomcat.

---

## 🖥️ Tecnologie utilizzate

| Tecnologia | Utilizzo |
|:---|:---|
| Java | Logica applicativa |
| Jakarta Servlet | Gestione delle richieste HTTP |
| JSP | Realizzazione delle pagine dinamiche |
| HTML5 | Struttura delle pagine |
| CSS3 | Stile e responsive design |
| JavaScript | Interattività e manipolazione DOM |
| AJAX / JSON | Comunicazione asincrona |
| MySQL | Database relazionale |
| JDBC | Connessione al database |
| Apache Tomcat 11 | Application server |
| Maven | Gestione delle dipendenze |
| IntelliJ IDEA | Ambiente di sviluppo |

---

## 🏗️ Architettura del progetto

Il progetto segue il pattern architetturale **MVC (Model-View-Controller)**, separando la gestione delle richieste, la logica applicativa e la presentazione dei dati.

### 📂 Struttura delle directory

```text
BookBoxProject/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── it/bookbox/
│       │       ├── controller/
│       │       └── model/
│       │           ├── bean/
│       │           └── dao/
│       │
│       ├── resources/
│       │
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── jsp/
│           │   │   ├── admin/
│           │   │   └── common/
│           │   ├── lib/
│           │   └── web.xml
│           │
│           ├── css/
│           ├── js/
│           ├── img/
│           └── homepage.jsp
│
├── images/
│   └── covers/
│
├── pom.xml
└── README.md
```

### 🔄 Diagramma MVC


- **Model:** contiene i bean, i DAO, la gestione del carrello e la logica applicativa.
- **View:** composta dalle pagine JSP e dalle risorse HTML, CSS e JavaScript.
- **Controller:** composto dalle Servlet che ricevono le richieste, effettuano i controlli e coordinano Model e View.

---

## 🗄️ Database

Il progetto utilizza **MySQL** come sistema di gestione del database relazionale.

Il database `bookbox_database` gestisce le principali entità applicative:

| Entità | Descrizione |
|:---|:---|
| Utenti | Informazioni degli utenti registrati |
| Libri | Catalogo dei libri disponibili |
| Generi | Categorie dei libri |
| LibroGenere | Relazione tra libri e generi |
| Ordini | Informazioni sugli acquisti effettuati |
| DettagliOrdine | Libri e quantità associati agli ordini |


## 🚀 Avvio del progetto

### Requisiti

- Java JDK 23
- Apache Tomcat 11
- MySQL Server
- Maven

### Procedura

1. Clonare la repository GitHub.
2. Creare il database MySQL `bookbox_database`.
3. Configurare il collegamento al database.
4. Configurare Apache Tomcat 11.
5. Distribuire il progetto su Tomcat.
6. Configurare HTTPS sul server Tomcat.
7. Avviare il server e accedere all'applicazione tramite browser.

---

## 🔐 Sicurezza

Il progetto prevede:

- Gestione delle sessioni per utenti autenticati e non autenticati.
- Controlli di validazione lato client e lato server.
- Password memorizzate in forma protetta.
- Separazione delle funzionalità in base al ruolo dell'utente.
- Comunicazione HTTPS.

---

## ♿ Accessibilità

Particolare attenzione è stata dedicata all'accessibilità dell'interfaccia, verificando il sito attraverso gli strumenti per sviluppatori di Mozilla Firefox.

Sono stati considerati in particolare:

- Navigazione tramite tastiera.
- Presenza di etichette testuali.
- Accessibilità degli elementi interattivi.

---

## 🎓 Contesto accademico

Progetto universitario realizzato nell'ambito del corso di **Tecnologie Software per il Web**.

L'obiettivo è la progettazione e lo sviluppo di un'applicazione web completa, applicando i principali concetti di programmazione Java, architettura MVC, gestione dei database relazionali e sviluppo frontend.

---

<div align="center">


**La tua prossima lettura ti aspetta**

</div>
