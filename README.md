Career Connect
Career Connect is a microservices-based job and career management platform built with Spring Boot. It allows users to manage professional profiles, explore job opportunities, and submit applications through independent, service-oriented components.

Architecture
The project uses:

Spring Boot 4.1.1
Spring Cloud 2025.1.3
Netflix Eureka for service discovery
API Gateway for centralized request routing
PostgreSQL for persistent storage
Spring Data JPA for database operations
Spring Security and JWT for profile-service authentication
OpenFeign for inter-service communication
Docker and Docker Compose for deployment
Swagger/OpenAPI for API documentation
Java 21

Services

Profile Service — Manages user profiles and authentication.
Job Service — Handles job listings and job-related operations.
Application Service — Manages job applications.
API Gateway — Routes requests to the appropriate microservice.
Eureka Server — Provides service registration and discovery.
PostgreSQL — Stores application data across the services.

Running with Docker
bash
docker compose up --build


Main endpoints:
API Gateway: http://localhost:7000
Eureka Dashboard: http://localhost:8761
Profile Service: http://localhost:7001
Job Service: http://localhost:7002
Application Service: http://localhost:7003
PostgreSQL: localhost:5432

Docker Compose creates a persistent PostgreSQL volume and a shared bridge network for communication between the service
