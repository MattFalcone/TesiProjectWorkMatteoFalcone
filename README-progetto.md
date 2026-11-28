# Museo Digitale - prototipo

Piattaforma per un museo: catalogo opere, eventi con prenotazione, feedback, dashboard.
I dati sono salvati su MySQL.

## Avvio
Database MySQL (Docker) - porta 3306:

    docker compose up -d

Backend (Java 23, Gradle) - porta 8080, dalla cartella principale:

    ./gradlew bootRun

Lo schema e i dati iniziali vengono creati da Flyway (src/main/resources/db/migration).

Frontend (Node 18+) - porta 4200:

    cd frontend
    npm install
    npm start

Aprire http://localhost:4200

## API
| Metodo | Endpoint | Descrizione |
|---|---|---|
| GET | /api/opere | Catalogo opere |
| GET | /api/eventi | Eventi con posti disponibili |
| POST | /api/prenotazioni | Crea prenotazione |
| GET | /api/feedback | Elenco feedback |
| POST | /api/feedback | Invia feedback |
| GET | /api/statistiche | Indicatori dashboard |
