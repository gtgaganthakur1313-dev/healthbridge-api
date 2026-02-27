# HealthBridge API 🏥

A production-ready Spring Boot REST API for managing patient records, built with a focus on Clean Architecture, high-speed testing, and containerization.

## 🚀 Key Features
- **Clean Architecture**: Separated Entity, DTO, and Domain layers using **MapStruct**.
- **Robust Validation**: Comprehensive input validation using JSR-303 annotations.
- **Error Handling**: Global exception handling providing standardized JSON error responses.
- **Observability**: Integrated **SLF4J** logging for traceability.
- **Testing**: 
  - **Unit Tests**: Mockito for service-level logic.
  - **Controller Tests**: MockMvc (Standalone) for fast, isolated API contract verification.

## 🛠️ Tech Stack
- **Java 17+**
- **Spring Boot 3.4+**
- **Spring Data JPA** (PostgreSQL ready)
- **Lombok & MapStruct**
- **JUnit 5 & Mockito**
- **Docker**

## 📦 How to Run

### Local Execution
1. Clone the repository.
2. Ensure you have Maven installed.
3. Run `mvn clean install`.
4. Run `mvn spring-boot:run`.

### Docker Execution
```bash
docker build -t healthbridge-api .
docker run -p 8080:8080 healthbridge-api