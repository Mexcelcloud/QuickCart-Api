### QuickCart API

A production-oriented Spring Boot application demonstrating modern backend engineering and DevOps practices.

### Overview

QuickCart API is a RESTful backend application built with Spring Boot to serve as the foundation for implementing production-grade DevOps workflows.

Rather than demonstrating infrastructure and automation on sample applications, QuickCart provides a realistic service that evolves through successive engineering milestones—from application development to containerization, CI/CD, cloud deployment, Kubernetes orchestration, and observability.

The project is developed incrementally, with each sprint introducing architectural improvements and operational capabilities that reflect modern software delivery practices.

### Objectives

QuickCart is designed to demonstrate the implementation of engineering practices across the complete application lifecycle.

### Current areas of focus include:

RESTful API development
Layered application architecture
Data persistence with Spring Data JPA
Validation and exception handling
API contract design using DTOs
Clean separation of concerns

### Upcoming milestones extend the project into:

Containerization with Docker
Continuous Integration & Continuous Delivery
Cloud deployment on AWS
Kubernetes orchestration
Monitoring and observability
Production operations

### Technology Stack
Category	Technology
Language	Java 17
Framework	Spring Boot
Build Tool	Gradle
Database	H2
Persistence	Spring Data JPA
Validation	Jakarta Bean Validation
Version Control	Git
Repository	GitHub

### Architecture

QuickCart follows a layered architecture that separates business logic, persistence, API contracts, and application concerns.

                 Client
                    │
                    ▼
             ProductController
                    │
                    ▼
             ProductService
                    │
                    ▼
             ProductMapper
            ↙             ↘
     ProductRequest   ProductResponse
                    │
                    ▼
                 Product
                  Entity
                    │
                    ▼
           ProductRepository
                    │
                    ▼
                H2 Database

### Current Features

RESTful CRUD API
Spring Data JPA persistence
H2 in-memory database
Bean Validation
Global Exception Handling
ResponseEntity implementation
DTO pattern
Object Mapper
Layered Architecture
Regression-tested endpoints

### Project Structure

quickcart-api
│
├── src
│   ├── main
│   │   ├── controller
│   │   ├── dto
│   │   ├── exception
│   │   ├── mapper
│   │   ├── model
│   │   ├── repository
│   │   ├── service
│   │   └── resources
│   │
│   └── test
│
├── gradle
├── build.gradle
└── README.md

### API Endpoints
Method	Endpoint	Description
GET	/products	Retrieve all products
GET	/products/{id}	Retrieve a product by ID
POST	/products	Create a product
PUT	/products/{id}	Update a product
DELETE	/products/{id}	Delete a product

### Running the Application

Clone the repository:

git clone https://github.com/mexcelcloud/quickcart-api.git

Navigate to the project directory:

cd quickcart-api

Run the application:

./gradlew bootRun

Windows PowerShell:

.\gradlew.bat bootRun

The application will be available at:

http://localhost:8080


### Development Roadmap

### Sprint 1 — Foundation ✅
Spring Boot
Gradle
Spring Data JPA
CRUD Operations
H2 Database

###Sprint 2 — Production Backend ✅
Bean Validation
Global Exception Handling
ResponseEntity
DTO Pattern
Mapper Pattern
Regression Testing

### Sprint 3 — API Quality 🚧
OpenAPI / Swagger
Structured Logging
Unit Testing
API Documentation

### Sprint 4 — DevOps
Docker
Docker Compose
GitHub Actions
Jenkins Pipeline

### Sprint 5 — Cloud
AWS EC2
Amazon RDS
IAM
S3

### Sprint 6 — Kubernetes
Deployments
Services
ConfigMaps
Secrets
Ingress

### Sprint 7 — Observability
Prometheus
Grafana
Loki
Alertmanager
Engineering Principles

The project is developed with an emphasis on production-oriented engineering practices.

### Key principles include:

Incremental architecture evolution
Clear separation of concerns
Clean and maintainable code
Versioned milestones
Continuous validation through regression testing
Documentation alongside implementation

Each sprint concludes with testing, documentation, and source control before introducing new functionality, reflecting the iterative nature of modern software delivery.

### About Bricks & Code

QuickCart is part of the Bricks & Code engineering initiative.

The project applies the same principles that underpin successful engineering disciplines—planning, structured execution, quality assurance, documentation, and continuous improvement—to software development and DevOps.

Rather than treating application development and operations as separate activities, QuickCart demonstrates how both disciplines integrate to deliver reliable, maintainable, and production-ready software systems.

### Project Status

### Current Release: v1.2

Status: Active Development

QuickCart continues to evolve through planned engineering milestones, with each release expanding both application capabilities and the supporting DevOps ecosystem.