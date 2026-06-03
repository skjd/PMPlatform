# Development Guide

## Prerequisites

- Java 17 or newer
- Maven
- Node.js and npm
- Docker and Docker Compose

## Start PostgreSQL

```powershell
cd deploy
docker compose up -d
```

The development database uses:

```text
Host: localhost
Port: 15432
Database: project_platform
User: pm_user
Password: pm_password_dev
```

## Start Backend

```powershell
cd backend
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

## Start Frontend

```powershell
cd frontend
npm install
npm run dev
```

Frontend URL:

```text
http://localhost:15173
```

## Verification

```powershell
cd backend
mvn test
```

```powershell
cd frontend
npm run build
```
