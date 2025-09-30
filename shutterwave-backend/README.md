## ShutterWave Event Photography Management System

### Project Overview

- **System Name**: ShutterWave Event Photography Management System
- **Tech Stack**: Spring Boot (Backend) + HTML/CSS/JavaScript (Frontend)
- **Purpose**: Manage event bookings, photographer assignments, photo uploads, billing, and customer communications for photography services.

### Status

- Backend is implemented in Spring Boot with REST controllers under `src/main/java/com/shutterwave/*` and a static frontend served from `src/main/resources/static`.
- This repository currently uses a classic Spring Boot structure (single repo) rather than the split `backend/` and `frontend/` folders mentioned in the PRD. No structural changes are required; keep the current layout.

---

### User Personas

1. **Mr. Thinesh** – Event Booking Manager
   - Schedules events with conflict detection
   - Assigns photographers based on availability and skills
   - Tracks event status in real time
   - Generates automated reminders

2. **Ms. Ruwani** – Customer Support Officer
   - Handles client inquiries via dashboard
   - Facilitates online bookings with real-time availability
   - Sends booking confirmations and notifications
   - Collects post-event feedback

3. **Mr. Arshad** – Senior Photographer
   - Views assigned shoots with location details
   - Updates shoot status via mobile interface
   - Uploads photos in batches
   - Checks equipment availability

4. **Ms. Kavindya** – Office Administrator
   - Generates invoices and processes payments
   - Configures system rules (pricing, cancellations)
   - Produces financial reports
   - Accesses audit logs

5. **Mr. Nimal** – Technical Support Assistant
   - Manages vendor databases and availability
   - Tracks contracts and purchase orders
   - Provides system troubleshooting
   - Integrates external APIs

6. **Ms. Priya** – Photo Editor
   - Processes batch uploads with metadata tagging
   - Applies watermarks and version control
   - Notifies clients when photos are ready
   - Searches media by EXIF data

---

### Core Features (Sprint 1 – High Priority)

- **Event Scheduling with Conflict Detection**
  - Calendar view; real-time conflict detection for overlapping bookings
  - Location and date validation
  - API: `POST /api/events/schedule`

- **Online Booking Portal**
  - Self-service booking interface and availability checking
  - APIs: `GET /api/availability`, `POST /api/bookings`

- **Photographer Assignment View**
  - Mobile-friendly shoot assignment interface
  - API: `GET /api/photographers/{id}/assignments`

- **Invoice Generation & Payment Processing**
  - APIs: `POST /api/invoices`, `POST /api/payments`

- **Vendor Management System**
  - Vendor dashboard and equipment availability tracking
  - APIs: `GET /api/vendors`, `PUT /api/vendors/{id}/availability`

- **Photo Batch Upload & Metadata Tagging**
  - Drag-and-drop batch upload, metadata extraction
  - APIs: `POST /api/photos/upload`, `POST /api/photos/metadata`

#### Medium Priority (Sprint 2)

- Assignment optimization, Email/SMS notifications, Mobile shoot updates,
  Configuration dashboard, Troubleshooting tools, Watermarking & version control

---

### Technical Requirements

Backend (Spring Boot)
- RESTful APIs; MySQL/PostgreSQL; Spring Security; JWT auth; file uploads; payment gateway

Frontend (HTML/CSS/JS)
- Responsive (mobile-first); vanilla JS; AJAX; clean UI; validation; real-time updates

Security
- JWT auth, RBAC, secure uploads (size/type), HTTPS in production, SQLi and XSS protection

Responsive Breakpoints
- Mobile: < 768px; Tablet: 768–1024px; Desktop: > 1024px

---

### Current Repository Structure (Do Not Change)

```
shutterwave-backend/
├── pom.xml
├── schema.sql
├── src/
│   └── main/
│       ├── java/com/shutterwave/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   └── service/
│       └── resources/
│           ├── application.properties
│           ├── schema.sql
│           └── static/ (frontend HTML/CSS/JS)
└── target/ ... (build output)
```

Notes:
- Frontend assets live in `src/main/resources/static` and are served by Spring Boot.
- Keep this structure; the PRD’s split `backend/` and `frontend/` layout is informational only.

---

### Getting Started

Prerequisites
- Java 17+
- Maven 3.9+
- MySQL or PostgreSQL (configure below)

Configuration
1. Copy `src/main/resources/application.properties` and set DB credentials, JWT secret, and optional CORS.
2. Ensure the DB exists and run `schema.sql` if not auto-applied.

Build & Run

```bash
mvn clean package
mvn spring-boot:run
```

By default the app runs at `http://localhost:8080`. Static frontend: `http://localhost:8080/` (see `src/main/resources/static/index.html`).

---

### Key Controllers and Endpoints

- `AuthController` – Authentication (JWT), login/register (if present)
- `BookingController` – Bookings: `GET /api/availability`, `POST /api/bookings`
- `ShootController` – Shoots & assignments: `GET /api/photographers/{id}/assignments`
- `InvoiceController` – Invoices: `POST /api/invoices`
- `PaymentController` – Payments: `POST /api/payments`
- `PhotoController` – Uploads/metadata: `POST /api/photos/upload`, `POST /api/photos/metadata`
- `VendorController` – Vendors: `GET /api/vendors`, `PUT /api/vendors/{id}/availability`
- `ContractController`, `ReportController`, `AuditLogController`, `DiagnosticsController`, `EquipmentController` – domain-specific ops

Refer to the individual controller classes under `src/main/java/com/shutterwave/controller/` for method-level details and request/response shapes.

---

### Frontend (Static)

Entry points under `src/main/resources/static/`:
- `index.html`, `dashboard.html`, `login.html`, `register.html`
- Feature pages such as `shoots.html`, `shoot-details.html`, `invoices.html`
- JS modules: `js/common.js`, `js/config.js`, `js/*.js` for API calls and UI utilities

Use vanilla JS and keep designs mobile-friendly. Reuse `js/common.js` and configuration from `static/config.json` as needed.

---

### Security

- JWT for API calls with role-based access (verify via `AuthController`/security config)
- CORS configured in `WebCorsConfig`
- Validate uploads (size/type) in `PhotoController`
- Use HTTPS in production; sanitize inputs on the frontend

---

### Cursor AI Prompt

Copy and paste the following into Cursor AI for feature work:

```
You are helping build the ShutterWave Event Photography Management System using Spring Boot (backend) and HTML/CSS/JavaScript (frontend).

CONTEXT:
- We have an existing Spring Boot backend with REST APIs
- Frontend needs to be built/modified using vanilla HTML, CSS, and JavaScript
- System manages event bookings, photographer assignments, photo uploads, billing, and customer support
- 6 user personas: Event Manager, Customer Support, Photographer, Administrator, Technical Support, Photo Editor

CRITICAL RULES:
1. DO NOT change the existing file structure
2. Keep the code simple and maintainable
3. Use existing backend APIs - do not create new endpoints unless absolutely necessary
4. Frontend should be responsive and mobile-friendly
5. Use vanilla JavaScript (no frameworks unless already in project)
6. Follow REST API conventions
7. Include proper error handling and validation

CURRENT TASK:
[Describe your specific task here - e.g., "Create the event scheduling calendar page with conflict detection"]

REQUIREMENTS FOR THIS TASK:
- [Specific requirement 1]
- [Specific requirement 2]
- [etc.]

EXISTING BACKEND ENDPOINTS:
- POST /api/events/schedule - Schedule new events
- GET /api/availability - Check booking availability
- POST /api/bookings - Create new booking
- GET /api/photographers/{id}/assignments - Get photographer assignments
- POST /api/invoices - Generate invoice
- POST /api/payments - Process payment
- POST /api/photos/upload - Upload photos
- GET /api/vendors - Get vendor list

Please implement this feature following the file structure, keeping code simple and clean, with proper comments explaining key logic.
```

---

### Example Cursor Tasks

Task 1: Create Event Scheduling Page

```
Using the ShutterWave system context above, create the event scheduling calendar page (frontend/event-schedule.html).

Requirements:
- Calendar view showing existing events
- Form to create new events with date, time, location, photographer
- Real-time conflict detection calling GET /api/events/conflicts
- Display validation errors clearly
- Submit to POST /api/events/schedule
- Mobile responsive design

Keep it simple with vanilla JavaScript and clean CSS.
```

Task 2: Build Photographer Dashboard

```
Using the ShutterWave system context, create the photographer dashboard (frontend/photographer-dashboard.html).

Requirements:
- Display assigned shoots from GET /api/photographers/{id}/assignments
- Show event location, time, client details
- Button to update shoot status (In Progress, Completed)
- Equipment checklist section
- Works well on mobile devices

Use simple card-based layout with clear action buttons.
```

---

### Success Metrics

- Booking time reduced by 40%
- Zero double-booking conflicts
- Photo delivery time reduced by 30%
- Invoice generation automated (100%)
- Customer satisfaction score > 4.5/5

---

### Development Tips

- Prefer incremental changes; keep controllers cohesive
- Reuse existing services and repositories (`service/`, `repository/`)
- Keep JS modular and avoid global state; use `common.js`
- Validate inputs both client- and server-side; return precise error messages
- Log meaningful events to `AuditLog`

---

### License

Proprietary – internal project (update if needed).

# ShutterWave Event Photography Management System
## Product Requirements Document & Cursor AI Prompt

---

## 🎯 PROJECT OVERVIEW

**System Name:** ShutterWave Event Photography Management System  
**Tech Stack:** Spring Boot (Backend) + HTML/CSS/JavaScript (Frontend)  
**Purpose:** Manage event bookings, photographer assignments, photo uploads, billing, and customer communications for photography services

---

## 👥 USER PERSONAS

### 1. **Mr. Thinesh** - Event Booking Manager
- Schedules events with conflict detection
- Assigns photographers based on availability and skills
- Tracks event status in real-time
- Generates automated reminders

### 2. **Ms. Ruwani** - Customer Support Officer
- Handles client inquiries via dashboard
- Facilitates online bookings with real-time availability
- Sends booking confirmations and notifications
- Collects post-event feedback

### 3. **Mr. Arshad** - Senior Photographer
- Views assigned shoots with location details
- Updates shoot status via mobile interface
- Uploads photos in batches
- Checks equipment availability

### 4. **Ms. Kavindya** - Office Administrator
- Generates invoices and processes payments
- Configures system rules (pricing, cancellations)
- Produces financial reports
- Accesses audit logs

### 5. **Mr. Nimal** - Technical Support Assistant
- Manages vendor databases and availability
- Tracks contracts and purchase orders
- Provides system troubleshooting
- Integrates external APIs

### 6. **Ms. Priya** - Photo Editor
- Processes batch uploads with metadata tagging
- Applies watermarks and version control
- Notifies clients when photos are ready
- Searches media by EXIF data

---

## 🚀 CORE FEATURES (SPRINT 1 - HIGH PRIORITY)

### Feature 1: Event Scheduling with Conflict Detection
- Calendar view for event scheduling
- Real-time conflict detection for overlapping bookings
- Location and date validation
- **API Endpoint:** `POST /api/events/schedule`

### Feature 2: Online Booking Portal
- Self-service booking interface
- Real-time availability checking
- Client-facing booking form
- **API Endpoint:** `GET /api/availability`, `POST /api/bookings`

### Feature 3: Photographer Assignment View
- Mobile-friendly shoot assignment interface
- Display location, time, and event details
- Push notifications for new assignments
- **API Endpoint:** `GET /api/photographers/{id}/assignments`

### Feature 4: Invoice Generation & Payment Processing
- Invoice creation interface
- Payment gateway integration
- Payment status tracking
- **API Endpoint:** `POST /api/invoices`, `POST /api/payments`

### Feature 5: Vendor Management System
- Vendor database dashboard
- Equipment availability tracking
- Rental coordination interface
- **API Endpoint:** `GET /api/vendors`, `PUT /api/vendors/{id}/availability`

### Feature 6: Photo Batch Upload & Metadata Tagging
- Drag-and-drop batch upload
- Automatic metadata extraction
- Image organization system
- **API Endpoint:** `POST /api/photos/upload`, `POST /api/photos/metadata`

---

## 📋 MEDIUM PRIORITY FEATURES (SPRINT 2)

- Photographer assignment optimization
- Email/SMS notifications for bookings
- Mobile shoot status updates
- System configuration dashboard
- Troubleshooting tools
- Watermarking and version control

---

## 🔧 TECHNICAL REQUIREMENTS

### Backend (Spring Boot)
- RESTful API architecture
- MySQL/PostgreSQL database
- Spring Security for authentication
- JWT token-based authorization
- File upload handling for images
- Payment gateway integration (Stripe/PayPal)

### Frontend (HTML/CSS/JavaScript)
- Responsive design (mobile-first)
- Vanilla JavaScript or simple framework
- AJAX for API calls
- Modern UI with clean navigation
- Form validation
- Real-time updates where applicable

### File Structure (DO NOT CHANGE)
```
project/
├── backend/
│   ├── src/main/java/com/shutterwave/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── model/
│   │   └── config/
│   └── src/main/resources/
├── frontend/
│   ├── index.html
│   ├── css/
│   ├── js/
│   └── assets/
└── README.md
```

---

## 🤖 CURSOR AI PROMPT

Copy and paste this into Cursor AI:

```
You are helping build the ShutterWave Event Photography Management System using Spring Boot (backend) and HTML/CSS/JavaScript (frontend).

CONTEXT:
- We have an existing Spring Boot backend with REST APIs
- Frontend needs to be built/modified using vanilla HTML, CSS, and JavaScript
- System manages event bookings, photographer assignments, photo uploads, billing, and customer support
- 6 user personas: Event Manager, Customer Support, Photographer, Administrator, Technical Support, Photo Editor

CRITICAL RULES:
1. DO NOT change the existing file structure
2. Keep the code simple and maintainable
3. Use existing backend APIs - do not create new endpoints unless absolutely necessary
4. Frontend should be responsive and mobile-friendly
5. Use vanilla JavaScript (no frameworks unless already in project)
6. Follow REST API conventions
7. Include proper error handling and validation

CURRENT TASK:
[Describe your specific task here - e.g., "Create the event scheduling calendar page with conflict detection"]

REQUIREMENTS FOR THIS TASK:
- [Specific requirement 1]
- [Specific requirement 2]
- [etc.]

EXISTING BACKEND ENDPOINTS:
- POST /api/events/schedule - Schedule new events
- GET /api/availability - Check booking availability
- POST /api/bookings - Create new booking
- GET /api/photographers/{id}/assignments - Get photographer assignments
- POST /api/invoices - Generate invoice
- POST /api/payments - Process payment
- POST /api/photos/upload - Upload photos
- GET /api/vendors - Get vendor list

Please implement this feature following the file structure, keeping code simple and clean, with proper comments explaining key logic.
```

---

## 💡 EXAMPLE CURSOR PROMPTS FOR SPECIFIC TASKS

### Task 1: Create Event Scheduling Page
```
Using the ShutterWave system context above, create the event scheduling calendar page (frontend/event-schedule.html).

Requirements:
- Calendar view showing existing events
- Form to create new events with date, time, location, photographer
- Real-time conflict detection calling GET /api/events/conflicts
- Display validation errors clearly
- Submit to POST /api/events/schedule
- Mobile responsive design

Keep it simple with vanilla JavaScript and clean CSS.
```

### Task 2: Build Photographer Dashboard
```
Using the ShutterWave system context, create the photographer dashboard (frontend/photographer-dashboard.html).

Requirements:
- Display assigned shoots from GET /api/photographers/{id}/assignments
- Show event location, time, client details
- Button to update shoot status (In Progress, Completed)
- Equipment checklist section
- Works well on mobile devices

Use simple card-based layout with clear action buttons.
```

---

## 📊 SUCCESS METRICS

- Booking time reduced by 40%
- Zero double-booking conflicts
- Photo delivery time reduced by 30%
- Invoice generation automated (100%)
- Customer satisfaction score > 4.5/5

---

## 🔐 SECURITY CONSIDERATIONS

- JWT authentication for all API calls
- Role-based access control (RBAC)
- Secure file upload with size/type validation
- HTTPS only for production
- SQL injection prevention
- XSS protection on frontend inputs

---

## 📱 RESPONSIVE DESIGN BREAKPOINTS

- Mobile: < 768px
- Tablet: 768px - 1024px
- Desktop: > 1024px

---

**Document Version:** 1.0  
**Last Updated:** Sprint 1 Planning  
**Project Team:** 2025-Y2-S1-NU-08


