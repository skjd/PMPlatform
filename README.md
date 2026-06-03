# PMPlatform

PMPlatform is a lightweight project management platform for individuals and small teams in the AI era. Traditional project management platforms are often complex, expensive, and oversized for focused development work. PMPlatform keeps the workflow small and practical so AI-assisted teams can plan, track, discuss, and deliver software more efficiently.

## Technology Stack

- Backend: Java 17, Spring Boot, MyBatis, Flyway
- Frontend: Vue 3, Vite, TypeScript, Element Plus, axios
- Database: PostgreSQL 16
- Deployment: Docker and Docker Compose
- Build tools: Maven and npm

## Repository Structure

```text
.
|-- backend/    # Spring Boot backend service
|-- frontend/   # Vue 3 frontend application
|-- database/   # Flyway database migration scripts
|-- deploy/     # Docker Compose and deployment configuration
|-- docs/       # Design notes and project documentation
`-- README.md   # Project overview
```

## Local Startup

### 1. Start PostgreSQL

```powershell
cd D:\LI_Task\PMPlatform\deploy
docker compose up -d
docker ps
```

Expected container:

```text
pm-postgres
```

Database connection:

```text
Host: localhost
Port: 15432
Database: project_platform
User: pm_user
Password: pm_password_dev
```

### 2. Start the Backend

```powershell
cd D:\LI_Task\PMPlatform\backend
mvn spring-boot:run
```

Backend URL:

```text
http://localhost:18080
```

Health check:

```powershell
curl http://localhost:18080/api/health
```

Expected response:

```json
{"status":"ok"}
```

### 3. Start the Frontend

```powershell
cd D:\LI_Task\PMPlatform\frontend
npm install
npm run dev
```

Frontend URL:

```text
http://localhost:15173
```

The development proxy forwards `/api` requests to:

```text
http://localhost:18080
```

## Current Feature Scope

- Project CRUD
- Task CRUD
- Task comments
- File path references for NAS or server-hosted files
- Design asset management for links and paths
- Project and task activity records
- Project activity feed

## Troubleshooting

### Database Connection Fails

Confirm the PostgreSQL container is running:

```powershell
cd D:\LI_Task\PMPlatform\deploy
docker ps
```

Restart it if needed:

```powershell
docker compose up -d
```

### Ports Are Already in Use

Check occupied ports:

```powershell
netstat -ano | findstr ":18080"
netstat -ano | findstr ":15173"
netstat -ano | findstr ":15432"
```

Run the backend on a temporary port:

```powershell
cd D:\LI_Task\PMPlatform\backend
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=18081"
```

If the backend port changes, update the proxy target in `frontend/vite.config.ts`.

## License

This project is released under the MIT License.