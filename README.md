# 🫒 OliveRAR — Cooperative Olive Management Platform

OliveRAR is a full-stack web application for managing an olive cooperative (*Coopérative Oléicole*). It covers the entire olive production lifecycle — from orchard management and harvest planning to logistics, worker coordination, and community interaction.

---

## 📋 Table of Contents

- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Features](#-features)
- [Prerequisites](#-prerequisites)
- [Installation](#-installation)
- [Configuration](#-configuration)
- [Running the Application](#-running-the-application)
- [Seed Data](#-seed-data)
- [User Roles](#-user-roles)
- [API Overview](#-api-overview)
- [Frontend Architecture](#-frontend-architecture)

---

## 🛠️ Tech Stack

| Layer      | Technology                                                    |
|------------|---------------------------------------------------------------|
| **Backend**    | Spring Boot 3.5.13, Java 21, Maven                       |
| **Frontend**   | Angular 21, Angular Material, Tailwind CSS 4              |
| **Database**   | MongoDB                                                   |
| **Auth**       | Spring Security + JWT (jjwt 0.11.5)                       |
| **Maps**       | Leaflet + leaflet.markercluster                           |
| **Calendar**   | FullCalendar 6                                            |
| **Images**     | Cloudinary                                                |
| **PDF**        | Handlebars + OpenHTMLToPDF                                |
| **Email**      | Spring Mail (SMTP)                                        |
| **AI Chat**    | n8n webhook integration (optional)                        |

---

## 📁 Project Structure

```
OliveRAR-Finale/
├── OliveRAR-Backend/          # Spring Boot REST API
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/cooperative/olive/
│   │   │   │   ├── config/        # CORS, Security, Cloudinary, JWT configs
│   │   │   │   ├── controller/    # REST controllers
│   │   │   │   ├── dto/           # Request/Response DTOs
│   │   │   │   ├── model/         # MongoDB documents & enums
│   │   │   │   ├── repository/    # MongoDB repositories
│   │   │   │   ├── security/      # JWT filter, auth entry point
│   │   │   │   └── service/       # Business logic services
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       ├── seed_logistique.js   # MongoDB seed script
│   │   │       └── templates/
│   │   │           └── report.hbs       # PDF report template
│   │   └── test/
│   ├── pom.xml
│   └── mvnw / mvnw.cmd               # Maven Wrapper
│
├── OliveRAR-Front/            # Angular SPA
│   ├── src/app/
│   │   ├── core/              # Auth guards, interceptors, config
│   │   ├── features/          # Feature modules by role
│   │   │   ├── responsable/          # Cooperative manager dashboard
│   │   │   ├── agriculteur/          # Farmer views
│   │   │   ├── responsable-logistique/  # Logistics manager
│   │   │   └── chef-recolte/         # Harvest chief
│   │   └── shared/            # Shared components & services
│   ├── package.json
│   └── angular.json
│
├── api_tests_sprint3_reel.md  # API test documentation
└── refactoring_recolte_plan.md
```

---

## ✨ Features

### 🔐 Authentication & Users
- JWT-based login/registration
- Forgot & reset password via email (token, 15-min expiry)
- User CRUD with pagination, filter by name/role
- Profile management with photo upload (Cloudinary)

### 🌳 Vergers (Orchards)
- CRUD with GPS coordinates (latitude/longitude)
- Track: surface area, tree count, olive type, estimated yield
- Statuses: `EN_CROISSANCE` → `PRET_POUR_RECOLTE` → `TERMINE`
- Interactive Leaflet map view with marker clustering

### ⚠️ Signalements (Orchard Issues)
- Report problems: disease, irrigation, pests, weather, other
- Severity levels: `FAIBLE`, `MOYENNE`, `CRITIQUE`
- Status tracking: `SIGNALE` → `EN_COURS` → `RESOLU`
- Photo attachments, GPS, notes, history

### 📅 Collectes (Harvest Collections)
- Schedule olive collections per orchard
- Assign harvest chief + worker team
- Calendar view with FullCalendar integration
- Statuses: `PLANIFIEE` → `EN_COURS` → `TERMINEE` / `ANNULEE`

### 🚛 Tournées (Tours / Rounds)
- Group multiple collectes into logistics tours
- Assign resources (vehicles, equipment) and workers
- Plan start/end times

### 📊 Récolte (Harvest Records)
- Record harvest data: quantity (kg), worker attendance, equipment checklist
- Attendance tracking: `PRESENT`, `ABSENT`, `RETARD`
- Aggregated views by tour
- **PDF report generation** per tour

### 🔧 Resources & Logistics
- Catalog resource types (vehicles, tractors, tools, accessories)
- Track individual units with unique codes (e.g., `CAM-001`, `TRC-001`)
- Status: `DISPONIBLE`, `AFFECTE`, `EN_MAINTENANCE`, `EN_PANNE`, `HORS_SERVICE`
- Maintenance tracking with threshold alerts

### 🔔 Alerts & Notifications
- System alerts (orchard maturity, etc.)
- Filter by role, by orchard
- Mark as read

### 💬 Communauté (Community Feed)
- Social feed for farmers
- Posts with images, likes, comments

### 📈 Dashboard & KPIs
- Global stats: total orchards, farmers, harvested quantity
- Harvest progress %, performance trends
- Issue breakdown by severity
- Activity stats per role
- Filterable by period (day/week/month)

### 🤖 AI Chat (Optional)
- Conversational agent via n8n webhook
- Queries planning, collectes, issues, alerts data

### 📝 Activity Log
- Full audit trail of system actions

---

## 📌 Prerequisites

Before installing, make sure you have the following installed:

| Tool       | Version   | Download                                                    |
|------------|-----------|-------------------------------------------------------------|
| **Java JDK** | 21+     | [Adoptium](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/) |
| **MongoDB**  | 6.0+    | [MongoDB Community](https://www.mongodb.com/try/download/community) |
| **Node.js**  | 20+     | [Node.js](https://nodejs.org/)                              |
| **npm**      | 10+     | Included with Node.js                                       |
| **Git**      | any     | [Git](https://git-scm.com/)                                 |

> **Optional:** [n8n](https://n8n.io/) for the AI chat feature.

### Verify installations

```bash
java -version        # Should show 21+
mongosh --version    # MongoDB shell
node -v              # Should show 20+
npm -v               # Should show 10+
```

---

## 🚀 Installation

### 1. Clone the repository

```bash
git clone <repository-url>
cd OliveRAR-Finale
```

### 2. Backend setup

```bash
cd OliveRAR-Backend
```

No dependency install step needed — the Maven Wrapper (`mvnw` / `mvnw.cmd`) handles everything automatically on first run.

### 3. Frontend setup

```bash
cd OliveRAR-Front
npm install
```

---

## ⚙️ Configuration

### Backend — Environment Variables

The backend uses [spring-dotenv](https://github.com/paulschwarz/spring-dotenv-processor), so you can create a `.env` file at the root of `OliveRAR-Backend/` or set system environment variables.

Create `OliveRAR-Backend/.env`:

```env
# ─── MongoDB ──────────────────────────────────────
MONGODB_URI=mongodb://127.0.0.1:27017/olive_db
MONGODB_DATABASE=olive_db

# ─── Server ───────────────────────────────────────
SERVER_PORT=8081

# ─── Email (for password reset) ──────────────────
MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USERNAME=your-email@gmail.com
MAIL_PASSWORD=your-app-password
APP_MAIL_FROM=no-reply@oliverar.local
APP_MAIL_RESET_SUBJECT=Reinitialisation de votre mot de passe - CoopOleicole

# ─── Cloudinary (for image uploads) ──────────────
CLOUDINARY_CLOUD_NAME=your-cloud-name
CLOUDINARY_API_KEY=your-api-key
CLOUDINARY_API_SECRET=your-api-secret
```

> **Note:** Email and Cloudinary are optional for basic usage. The app will start without them, but password reset emails and image uploads will not work.

### Frontend — API URL

The API base URL is configured in:  
`OliveRAR-Front/src/app/core/config/api.config.ts`

```typescript
export const API_BASE_URL = 'http://localhost:8081';
export const API_PREFIX = `${API_BASE_URL}/api`;
```

Change the port if your backend runs on a different one.

---

## ▶️ Running the Application

### 1. Start MongoDB

Make sure MongoDB is running on `localhost:27017`:

```bash
# If installed as a service, it should already be running.
# Otherwise:
mongod
```

### 2. Start the Backend

```bash
cd OliveRAR-Backend

# Linux / macOS
./mvnw spring-boot:run

# Windows (PowerShell)
.\mvnw.cmd spring-boot:run
```

The backend will start on **http://localhost:8081**.

You should see in the logs:
```
Tomcat started on port(s): 8081 (http) with context path ''
Started OliveApplication in X.XXX seconds
```

### 3. Start the Frontend

```bash
cd OliveRAR-Front
npm start
# or
npx ng serve
```

The frontend will start on **http://localhost:4200**.

### 4. Open the App

Navigate to **http://localhost:4200** in your browser.

---

## 🌱 Seed Data

A MongoDB seed script is provided for the logistics module (resource types and units):

```bash
cd OliveRAR-Backend/src/main/resources

# Run with mongosh
mongosh "mongodb://127.0.0.1:27017/olive_db" seed_logistique.js
```

This creates:
- **8 resource types** — Camion SCANIA 25T, Tracteur JOHN DEERE 6M, Benne basculante 10T, Vibrateur électrique VB-200, Filet de récolte 6x8m, Caisse palette 300kg, Tronçonneuse élagueuse, Échelle en bois 4m
- **8 resource units** — CAM-001, CAM-002, TRC-001, BEN-001, VIB-001, VIB-002, FIL-001, FIL-002

---

## 👥 User Roles

| Role                          | Description                                | Key Access                                           |
|-------------------------------|--------------------------------------------|------------------------------------------------------|
| `RESPONSABLE_COOPERATIVE`     | Cooperative Manager (Admin)                | Dashboard, KPIs, users, orchards map, tours, collectes, resources, alerts |
| `RESPONSABLE_LOGISTIQUE`      | Logistics Manager                          | Tours, collectes, resources, units, calendar          |
| `AGRICULTEUR`                 | Farmer                                     | Orchards, issue reports, community feed, notifications |
| `RESPONSABLE_CHEF_RECOLTE`    | Harvest Chief                              | My tours, harvest recording, activity log             |
| `OUVRIER`                     | Worker                                     | Managed by other roles                                |

---

## 🔌 API Overview

| Endpoint                | Description                   | Auth Required |
|-------------------------|-------------------------------|:---:|
| `POST /api/auth/login`  | Login, returns JWT            | ❌ |
| `POST /api/auth/register` | Register new user           | ❌ |
| `POST /api/auth/forgot-password` | Send reset email     | ❌ |
| `GET /api/users`         | List users (paginated)       | ✅ |
| `GET /api/verger`        | List orchards                | ✅ |
| `GET /api/verger-issues` | List orchard issues          | ✅ |
| `GET /api/collectes`     | List collectes               | ✅ |
| `GET /api/tournees`      | List tours                   | ✅ |
| `GET /api/recoltes`      | List harvest records         | ✅ |
| `GET /api/recoltes/tour/{id}/report` | Download PDF report | ✅ |
| `GET /api/types-ressources` | List resource types       | ✅ |
| `GET /api/unites`        | List resource units          | ✅ |
| `GET /api/alerts`        | List alerts                  | ✅ |
| `GET /api/posts`         | Community feed               | ✅ |
| `GET /api/activites`     | Activity log                 | ✅ |
| `GET /api/dashboard/cooperative` | Dashboard KPIs        | ✅ |
| `POST /api/chat`         | AI chat (n8n proxy)          | ✅ |
| `GET /api/ai/*`          | AI data endpoints            | ❌ |
| `GET /api/planning/*`    | Planning summaries           | ✅ |

> All authenticated endpoints require a `Authorization: Bearer <token>` header.

---

## 🖥️ Frontend Architecture

The frontend uses **standalone Angular components** with lazy-loaded routes, organized by role:

```
/responsable/         → Cooperative manager dashboard
/agriculteur/         → Farmer views
/responsable-logistique/ → Logistics manager views
/chef-recolte/        → Harvest chief views
```

**Shared components:** chat widget, sidebar, profile, Leaflet map, toast notifications  
**Auth:** Route guards per role + HTTP interceptor for JWT injection

---

## 📄 MongoDB Collections

`users` · `vergers` · `collectes` · `tournees` · `recoltes` · `alerts` · `posts` · `activites` · `typesRessources` · `unites` · `verger_issues`

---

## 📝 License

*To be determined.*

