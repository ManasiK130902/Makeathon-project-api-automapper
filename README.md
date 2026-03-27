# 🚀 OBDX UI Accelerator + API Auto Mapper

**Hackathon POC** — Auto-generates Angular UI components from API JSON schemas for OBDX banking applications.

## Architecture

```
┌─────────────────────────┐     HTTP      ┌──────────────────────────┐
│   Angular 17 Frontend   │ ◄──────────► │  Spring Boot 3.2 Backend │
│   (Port 4200)           │    REST API   │  (Port 8080)             │
│                         │               │                          │
│  • JSON Input Screen    │               │  • API Parser Service    │
│  • Field Mapping View   │               │  • Code Generator Service│
│  • Code Preview Tabs    │               │  • Smart Type Detection  │
│  • Copy-to-Clipboard    │               │  • Banking Field Mapping │
└─────────────────────────┘               └──────────────────────────┘
```

## Prerequisites

- **Java 17+** (JDK) — [Download](https://adoptium.net/)
- **Maven 3.8+** — [Download](https://maven.apache.org/download.cgi)
- **Node.js 18+** — [Download](https://nodejs.org/)
- **Angular CLI** — `npm install -g @angular/cli`

## 🔧 Step-by-Step Setup

### Step 1: Start the Spring Boot Backend

```bash
cd backend
mvn spring-boot:run
```

Backend starts at: **http://localhost:8080**

Verify it works:
```bash
curl http://localhost:8080/api/accelerator/health
# Should return: {"status":"UP","service":"OBDX UI Accelerator"}
```

### Step 2: Start the Angular Frontend

```bash
cd frontend
npm install
ng serve
```

Frontend starts at: **http://localhost:4200**

### Step 3: Use the Application

1. Open **http://localhost:4200** in your browser
2. Click **"Load Sample"** to load example banking JSON
3. Click **"⚡ Generate OBDX Components"**
4. View:
   - **Field Mappings** — shows detected types and UI component mappings
   - **Form HTML** — generated Angular reactive form template
   - **Form TS** — generated TypeScript component code
   - **Table HTML/TS** — generated table component
   - **CSS** — OBDX-themed styling
5. Click **📋 Copy** to copy any generated code

### Example JSON Input

```json
{
  "accountNumber": "123456789",
  "customerName": "John Doe",
  "emailAddress": "john@example.com",
  "mobileNumber": "9876543210",
  "balance": 50000.75,
  "accountType": "Savings",
  "isActive": true,
  "openingDate": "2024-01-15",
  "remarks": "Primary account"
}
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/accelerator/health` | Health check |
| POST | `/api/accelerator/parse` | Parse JSON → field mappings |
| POST | `/api/accelerator/generate` | Generate full Angular components |

## Smart Mapping Rules

| Field Pattern | Detected As | UI Component |
|---------------|-------------|--------------|
| `*date*` | date | datepicker |
| `*email*` | email | email-input |
| `*phone*`, `*mobile*` | string | phone-input |
| `*type*`, `*status*` | string | dropdown |
| `*active*`, `*enabled*` | boolean | toggle |
| `*amount*`, `*balance*` | number | currency-input |
| `*description*`, `*remarks*` | string | textarea |

## Project Structure

```
obdx-ui-accelerator/
├── backend/                          # Spring Boot 3.2
│   ├── pom.xml
│   └── src/main/java/com/obdx/accelerator/
│       ├── ObdxUiAcceleratorApplication.java
│       ├── config/CorsConfig.java
│       ├── controller/AcceleratorController.java
│       ├── dto/
│       │   ├── ApiSchemaRequest.java
│       │   ├── FieldMapping.java
│       │   └── GeneratedComponent.java
│       └── service/
│           ├── ApiParserService.java      # JSON → Field analysis
│           └── CodeGeneratorService.java  # Fields → Angular code
│
└── frontend/                         # Angular 17
    ├── package.json
    ├── angular.json
    └── src/
        ├── index.html
        ├── styles.css
        ├── main.ts
        └── app/
            ├── app.component.ts
            └── accelerator/
                ├── accelerator.component.ts
                ├── accelerator.component.html
                ├── accelerator.component.css
                └── accelerator.service.ts
```

## For Hackathon Judges

**What it does:** Reduces OBDX UI development time by auto-generating production-ready Angular components from API schemas.

**Key differentiators:**
- Banking-aware field detection (account numbers, balances, dates)
- OBDX-compatible component generation
- No third-party UI dependencies
- Smart validation mapping
- Copy-paste ready code output
