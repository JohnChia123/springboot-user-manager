---
name: run-usermanager
description: Launch the springboot-user-manager app (MySQL via Docker + Spring Boot server) and verify it's serving requests. Use when asked to run, start, or test the user-manager app, or to confirm a code change works against the real running app.
---

# Run usermanager

Spring Boot REST API (`com.example.usermanager`) backed by MySQL. Server listens on port 8080; MySQL runs in Docker on port 3306.

## 1. Start MySQL

```bash
docker compose up -d
```

This starts a `mysql:8.4` container (`user-manager-mysql`) with database `usermanager`, user `root`, password `root` (see `docker-compose.yml`). Wait for it to be healthy before starting the app:

```bash
until docker exec user-manager-mysql mysqladmin ping -uroot -proot --silent 2>/dev/null; do sleep 1; done
```

## 2. Start the app

```bash
mvn clean compile
mvn spring-boot:run
```

Run this with `run_in_background: true` — it's a long-lived server. Wait for `Started UserManagerApplication` in the logs before treating it as ready. `spring.jpa.hibernate.ddl-auto=update` means the schema is created/updated automatically on startup — no manual migration step needed.

## 3. Verify it's serving requests

```bash
curl -s -X POST localhost:8080/users -H 'Content-Type: application/json' -d '{"username":"alice","nickname":"Ali"}'
curl -s localhost:8080/users
```

Endpoints (all under `/users`, JSON body/response):
- `POST /users` — create (`{username, nickname}`)
- `GET /users` — list all
- `GET /users/{id}` — get one
- `PUT /users/{id}` — update nickname (`{nickname}`)
- `DELETE /users/{id}` — delete

## Shutdown

Stop the background `mvnw spring-boot:run` process, then:

```bash
docker compose down
```

Add `-v` to also drop the MySQL volume (only if the user wants a clean database next time — this deletes data).
