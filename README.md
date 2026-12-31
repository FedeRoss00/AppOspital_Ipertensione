# 🩺 Sistema di Telemedicina per Pazienti Ipertesi

> Progetto universitario sviluppato per l'esame di **Ingegneria del Software** — Università degli Studi di Verona (2023)  
> Autori: **Federico Rossato**, **Riccardo Tosi**

---

## 📋 Descrizione

Sistema software desktop di **telemedicina** progettato per supportare la gestione clinica di pazienti affetti da ipertensione arteriosa. Il sistema consente la comunicazione strutturata tra medici specialisti e pazienti, facilitando il monitoraggio delle terapie, la registrazione delle rilevazioni pressorie e la segnalazione automatica di situazioni critiche.

Il progetto nasce dalla consapevolezza che l'ipertensione arteriosa è **tra i principali fattori di rischio cardiovascolare a livello globale**, e che la tecnologia digitale può migliorare concretamente la qualità delle cure e l'aderenza al trattamento farmacologico.

---

## ✨ Funzionalità Principali

### 👨‍⚕️ Lato Medico
- **Dashboard con alert automatici** — al login il medico visualizza immediatamente i pazienti con valori pressori anomali o che non seguono la terapia prescritta da più di 3 giorni consecutivi
- **Gestione terapie** — inserimento, modifica e storico completo delle terapie antipertensive per ogni paziente (farmaci, dosaggi, indicazioni di assunzione, date di validità)
- **Monitoraggio andamento** — visualizzazione grafica delle rilevazioni pressorie con filtri settimanale, mensile, annuale e totale, con calcolo automatico delle medie
- **Aggiornamento dati paziente** — annotazioni su fattori di rischio (fumo, alcol, obesità), patologie pregresse e comorbidità

### 🧑‍💼 Lato Paziente
- **Registrazione rilevazioni** — inserimento giornaliero di pressione sistolica (SBP) e diastolica (DBP), sintomi e farmaci assunti
- **Verifica coerenza terapia** — il sistema controlla che i farmaci assunti siano coerenti con la terapia attiva e avvisa il paziente in caso di discrepanze
- **Alert emergenza** — in caso di valori critici (diastolica ≥ 110 e sistolica ≥ 180), il sistema avvisa immediatamente il paziente di contattare i soccorsi
- **Terapia supplementare** — il paziente può notificare al medico eventuali terapie aggiuntive in corso
- **Recupero credenziali** — sistema di recupero password via email

### 🔔 Alert e Notifiche Automatiche
Il sistema distingue due livelli di gravità per gli alert ai medici:
| Livello | Condizione | Tipo di segnalazione |
|---|---|---|
| ⚠️ Attenzione | Ipertensione grado 1-2 o borderline | Segnalazione standard al login |
| 🚨 Urgenza | Ipertensione grado 3 (sistolica ≥ 180 / diastolica ≥ 110) | Alert immediato prioritario |

---

## 🏗️ Architettura e Pattern

### Pattern Architetturale — MVC
Il sistema è strutturato secondo il pattern **Model-View-Controller**, che garantisce una netta separazione tra logica dei dati, interfaccia utente e logica applicativa:

```
├── Model      → Gestione dei dati (Paziente, Medico, Terapia, Rilevazione, Farmaco)
├── View       → Interfacce JavaFX, progettate con Scene Builder
└── Controller → Logica applicativa e orchestrazione delle interazioni
```

### Pattern di Progettazione
- **DAO (Data Access Object)** — accesso al database disaccoppiato dalla logica di business, implementato tramite interfacce `*Dao` e classi `*DaoImpl`
- **Observer** — aggiornamento automatico delle `TableView` dopo ogni modifica di terapie o rilevazioni
- **Iterator** — scorrimento sequenziale delle liste di terapie e rilevazioni senza dipendenza dalla struttura sottostante

---

## 🛠️ Tecnologie Utilizzate

| Tecnologia | Utilizzo |
|---|---|
| **Java** | Linguaggio principale, logica applicativa e pattern MVC |
| **JavaFX** | Interfaccia grafica desktop |
| **Scene Builder** | Progettazione visuale dei layout FXML |
| **MySQL** | Database relazionale per la persistenza dei dati |
| **IntelliJ IDEA** | IDE di sviluppo |
| **Code With Me** (JetBrains) | Sviluppo collaborativo in tempo reale |
| **GitHub** | Versionamento e condivisione del codice |

---

## 🗄️ Struttura del Database

Il sistema utilizza un database MySQL con le seguenti entità principali:

- `Utente` — credenziali di accesso (email, password, tipo: medico/paziente)
- `Paziente` — dati anagrafici, fattori di rischio, comorbidità, medico di riferimento
- `Medico` — dati anagrafici e pazienti assegnati
- `Terapia` — farmaci prescritti, dosaggi, date di validità, indicazioni
- `Rilevazione` — misurazioni pressorie giornaliere, sintomi, farmaci assunti
- `Farmaco` — elenco farmaci antipertensivi disponibili

---

## 🚀 Installazione e Avvio

### Prerequisiti
- **Java JDK 11+**
- **MySQL 8.0+**
- **IntelliJ IDEA** (consigliato) o qualsiasi IDE compatibile con Java/JavaFX

### Configurazione del Database
1. Crea un database MySQL locale
2. Importa lo schema SQL presente nella cartella `/database` del progetto
3. Aggiorna le credenziali di connessione nel file `DbConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/nome_database";
private static final String USER = "tuo_utente";
private static final String PASSWORD = "tua_password";
```

### Avvio del progetto
1. Clona il repository:
```bash
git clone https://github.com/FedeRoss00/AppOspital_Ipertensione.git
```
2. Apri il progetto in IntelliJ IDEA
3. Configura il database come descritto sopra
4. Esegui la classe principale `Main.java`

---

## 🧪 Testing e Validazione

Il progetto è stato validato attraverso tre livelli di testing:

**1. Ispezione continua del codice**
Sviluppo in pair-programming real-time tramite "Code With Me", con revisione reciproca di ogni porzione di codice scritta.

**2. Test degli sviluppatori**
Test sistematici su tutti i casi d'uso principali, inclusi:
- Login con credenziali corrette, errate e mancanti
- Comportamento del sistema con database vuoto
- Inserimento di rilevazioni e terapie con dati validi e non validi
- Verifica di tutti gli alert e avvisi di sistema
- Controllo che non sia possibile inserire terapie duplicate o rilevazioni con stessa data

**3. Test con utenti generici**
Il software è stato sottoposto a test con utenti non tecnici, che si sono immedesimati nel ruolo di medico o paziente senza guida. I feedback raccolti hanno portato a miglioramenti nell'usabilità dell'interfaccia.

---

## 📐 Diagrammi UML

Il progetto include documentazione UML completa:
- **Use Case Diagram** — casi d'uso per medico e paziente
- **Activity Diagram** — flussi di attività per entrambi gli attori
- **Sequence Diagram** — login, inserimento rilevazione, gestione terapie, alert
- **Class Diagram** — struttura completa delle classi con relazioni e dipendenze

La documentazione completa è disponibile nella relazione tecnica allegata al repository.

---

## 👥 Autori

| Nome |
|---|
| Federico Rossato |
| Riccardo Tosi |

---

## ⚠️ Nota

Progetto universitario a scopo didattico: non è un dispositivo medico e non va utilizzato con dati sanitari reali.

---

## 📚 Contesto Accademico

- **Corso:** Ingegneria del Software
- **Università:** Università degli Studi di Verona
- **Anno:** 2023
- **Linguaggio principale:** Java / JavaFX
