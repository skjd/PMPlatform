# Backend Service

This directory contains the Spring Boot backend for PMPlatform.

## Technology Stack

- Java 17
- Spring Boot
- Maven
- MyBatis
- PostgreSQL Driver
- Flyway
- Validation

## Local Startup

Start PostgreSQL first:

```powershell
cd ..\deploy
docker compose up -d
```

Start the backend:

```powershell
cd ..\backend
mvn spring-boot:run
```

The backend listens on port `18080` by default.

Use a temporary port if `18080` is occupied:

```powershell
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=18081"
```

The default development database URL is:

```text
jdbc:postgresql://localhost:15432/project_platform
```

To use port `5432`, set the environment variable before startup:

```powershell
$env:POSTGRES_PORT = "5432"
mvn spring-boot:run
```

## Health Check

```text
http://localhost:18080/api/health
```

Expected response:

```json
{"status":"ok"}
```

## API Smoke Tests

List projects:

```bash
curl http://localhost:18080/api/projects
```

Create a project:

```bash
curl -X POST http://localhost:18080/api/projects \
  -H "Content-Type: application/json" \
  -d '{"projectCode":"P-001","name":"Motor Controller Project","status":"planning","ownerId":1,"startDate":"2026-06-01","endDate":"2026-08-31"}'
```

List tasks:

```bash
curl http://localhost:18080/api/tasks
```

Create a task:

```bash
curl -X POST http://localhost:18080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"projectId":1,"title":"Review schematic design","taskType":"HARDWARE","status":"TODO","priority":"HIGH","assigneeId":2,"dueDate":"2026-06-15"}'
```