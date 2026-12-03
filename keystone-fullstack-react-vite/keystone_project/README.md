# Keystone Field Operations — Spring Boot + React Vite

This package contains the supplied Spring Boot/MySQL backend and a new React + Vite + JavaScript frontend wired to the REST endpoints found in that backend.

## Project layout

- `backend/` — original Spring Boot application source, Maven wrapper, and configuration
- `frontend/` — React/Vite application

## Frontend features

- Login, registration, current-user profile, and logout using the backend JWT endpoints
- Role-aware profile display (the backend remains responsible for authorization)
- Dashboard with live work-order, customer, and technician counts
- Customer create/list/update/delete
- Site create/list/update/delete, scoped to a selected customer
- Technician create/list/update/delete and availability display
- Work-order create/list/update/delete, priority/status display, and quick status transitions
- Responsive sidebar, searchable tables, modal forms, and mobile layout

## Run locally

### 1. Configure and run the backend

Requirements: Java 17+ (match your `pom.xml`) and MySQL.

The backend defaults in `src/main/resources/application.properties` are:

- Port: `6969`
- Database: `jdbc:mysql://localhost:3306/field?createDatabaseIfNotExist=true`
- Username: `root`
- Password: `12345678`

Prefer environment variables for local overrides rather than committing credentials:

```bash
DB_URL='jdbc:mysql://localhost:3306/field?createDatabaseIfNotExist=true' \
DB_USERNAME='root' DB_PASSWORD='your-password' \
JWT_SECRET='use-a-long-random-secret' \
./mvnw spring-boot:run
```

On Windows use `mvnw.cmd spring-boot:run` and set the same environment variables in PowerShell/CMD.

### 2. Run the frontend

```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```

Open `http://localhost:5173`. The frontend defaults to `http://localhost:6969`; set `VITE_API_BASE_URL` in `frontend/.env` if the backend uses another URL.

### 3. Production build

```bash
cd frontend
npm run build
npm run preview
```

## API routes used

| Feature | Backend routes |
|---|---|
| Authentication | `/api/user_auth/register`, `/login`, `/me`, `/logout` |
| Customers | `/api/customers/create`, `/getAll`, `/update/{id}`, `/delete/{id}` |
| Sites | `/sites/create`, `/all/{customer_id}`, `/update/{id}`, `/delete/{id}` |
| Technicians | `/api/technician/create`, `/all`, `/update/{id}`, `/delete/{id}` |
| Work orders | `/api/work-orders` and `/{id}/status` |

## Important integration notes

1. Site listing in the supplied backend requires a customer ID, so the Sites page first asks you to select a customer.
2. The backend uses enum values exactly as declared in Java (`ADMIN`, `MANAGER`, `DISPATCHER`, `TECHNICIAN`, `CUSTOMER`; work-order status values such as `IN_PROGRESS`).
3. Backend authorization rules still apply. Some actions are restricted to particular roles; the UI does not replace server-side permission checks.
4. The supplied backend's `/api/notificatoins/send` endpoint is a send-only endpoint and has no notification listing endpoint. A notification history page cannot be populated from the current API.
5. The backend has password reset/change endpoints, but no reset-token URL contract is exposed in the frontend. Those flows are not represented in this initial UI.
6. The frontend uses the field names from the backend DTOs/entities. If your local backend has since changed, update the API adapter and forms to match it.

## Security reminder

The uploaded backend configuration contains a mail credential and development database/JWT defaults. Rotate any real credentials, move secrets to environment variables, and use a strong JWT secret before sharing or deploying this project. Avoid committing `.env` files.
