# Event-Driven Orders Platform

Cloud-native demo showing **Java 17, Spring Boot, Kafka, PostgreSQL, Angular, Docker, Kubernetes, Terraform-ready**.

## Why this repo?
- Banking-grade **event-driven** patterns (orders -> payments -> notifications)
- **JWT-secured** REST APIs with OpenAPI docs
- **CI/CD** with GitHub Actions
- **Local dev** via docker-compose; **prod-ready** K8s manifests

## Quickstart (local)
```bash
# Infra: Kafka + Postgres
cd devops/compose
docker compose up -d

# Backend
cd ../../backend
./mvnw spring-boot:run

# Frontend
cd ../frontend
npm i && npm start
```
Open UI: http://localhost:4200  
Open API docs: http://localhost:8080/swagger-ui/index.html
