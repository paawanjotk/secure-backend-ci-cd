# Business Management REST API

## Overview

This is a **production-grade RESTful backend service** built with Spring Boot that manages business entities: **Users**, **Orders**, and **Transactions**. The application follows a **layered architecture** pattern with clear separation of concerns: Controllers → Services → Repositories → Models.

### Key Features
- ✅ Complete CRUD operations for Users, Orders, and Transactions
- ✅ RESTful API design with proper HTTP status codes
- ✅ Global exception handling with custom error responses
- ✅ Comprehensive unit tests (>70% code coverage)
- ✅ Logging with SLF4J/Logback
- ✅ JPA/Hibernate ORM with H2 in-memory database
- ✅ Input validation with Jakarta Validation
- ✅ Spring Security integration
- ✅ Maven-based build with Checkstyle code quality checks
- ✅ Multi-layer testing: Service, Controller, and Integration tests

---

## Application Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      REST API Layer                         │
│  UserController | OrderController | TransactionController  │
└─────────────────────────┬───────────────────────────────────┘
                          │
┌─────────────────────────▼───────────────────────────────────┐
│                    Service Layer                            │
│  UserService | OrderService | TransactionService           │
│  (Business Logic, Validation, Transactions)                │
└─────────────────────────┬───────────────────────────────────┘
                          │
┌─────────────────────────▼───────────────────────────────────┐
│                  Repository Layer                           │
│  UserRepository | OrderRepository | TransactionRepository  │
│  (Data Access, Queries)                                    │
└─────────────────────────┬───────────────────────────────────┘
                          │
┌─────────────────────────▼───────────────────────────────────┐
│               Database Layer (H2/JPA)                       │
│              users | orders | transactions                  │
└─────────────────────────────────────────────────────────────┘
```

---

## Database Schema

### Users Table
```sql
CREATE TABLE users (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_name VARCHAR(255) NOT NULL,
  email VARCHAR(255) UNIQUE NOT NULL,
  phone VARCHAR(20),
  address VARCHAR(255),
  city VARCHAR(100),
  state VARCHAR(100),
  zip_code VARCHAR(10),
  active BOOLEAN DEFAULT true,
  created_at TIMESTAMP,
  updated_at TIMESTAMP,
  created_by VARCHAR(100),
  updated_by VARCHAR(100)
);
```

### Orders Table
```sql
CREATE TABLE orders (
  order_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  order_number VARCHAR(100) UNIQUE,
  total_amount DECIMAL(10,2),
  status VARCHAR(50),
  description TEXT,
  order_date TIMESTAMP,
  delivery_date TIMESTAMP,
  created_at TIMESTAMP,
  updated_at TIMESTAMP,
  created_by VARCHAR(100),
  updated_by VARCHAR(100),
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);
```

### Transactions Table
```sql
CREATE TABLE transactions (
  transaction_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  order_id BIGINT NOT NULL,
  transaction_number VARCHAR(100) UNIQUE,
  amount DECIMAL(10,2),
  type VARCHAR(50),
  status VARCHAR(50),
  payment_method VARCHAR(50),
  reference_number VARCHAR(100),
  transaction_date TIMESTAMP,
  created_at TIMESTAMP,
  updated_at TIMESTAMP,
  created_by VARCHAR(100),
  updated_by VARCHAR(100),
  FOREIGN KEY (order_id) REFERENCES orders(order_id)
);
```

---

## Prerequisites

- **Java 17+** (OpenJDK or Oracle JDK)
- **Maven 3.8.1+**
- **Git** (for version control)

Verify installations:
```bash
java -version
mvn -version
```

---

## Getting Started

### 1. Clone Repository
```bash
git clone <repository-url>
cd business-api
```

### 2. Build Application
```bash
# Build project and run all tests
mvn clean package

# Or just compile
mvn clean compile

# Run checkstyle validation
mvn checkstyle:check

# Run tests
mvn test

# Generate code coverage report
mvn jacoco:report
```

### 3. Run Application
```bash
# Run Spring Boot application
mvn spring-boot:run

# Or run JAR directly
java -jar target/business-api-1.0.0.jar
```

### 4. Access Application

- **API Base URL**: `http://localhost:8080/api`
- **H2 Console**: `http://localhost:8080/h2-console`
- **Health Check**: `http://localhost:8080/actuator/health`

---

## API Endpoints

### User Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users` | Get all users |
| GET | `/api/users/{userId}` | Get user by ID |
| POST | `/api/users` | Create new user |
| PUT | `/api/users/{userId}` | Update user |
| DELETE | `/api/users/{userId}` | Delete user |
| GET | `/api/users/active/all` | Get all active users |
| GET | `/api/users/city/{city}` | Get users by city |
| GET | `/api/users/state/{state}` | Get users by state |
| GET | `/api/users/email?email=...` | Get user by email |

#### Create User Example
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "John Doe",
    "email": "john@example.com",
    "phone": "1234567890",
    "address": "123 Main St",
    "city": "New York",
    "state": "NY",
    "zipCode": "10001"
  }'
```

### Order Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{orderId}` | Get order by ID |
| POST | `/api/orders` | Create new order |
| PUT | `/api/orders/{orderId}` | Update order |
| DELETE | `/api/orders/{orderId}` | Delete order |
| GET | `/api/orders/user/{userId}` | Get orders by user |
| GET | `/api/orders/status/{status}` | Get orders by status |
| GET | `/api/orders/number?orderNumber=...` | Get order by number |

#### Create Order Example
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "orderNumber": "ORD-001",
    "user": {"userId": 1},
    "totalAmount": 100.00,
    "status": "PENDING",
    "orderDate": "2026-01-19T10:00:00"
  }'
```

### Transaction Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/transactions` | Get all transactions |
| GET | `/api/transactions/{transactionId}` | Get transaction by ID |
| POST | `/api/transactions` | Create new transaction |
| PUT | `/api/transactions/{transactionId}` | Update transaction |
| DELETE | `/api/transactions/{transactionId}` | Delete transaction |
| GET | `/api/transactions/order/{orderId}` | Get transactions by order |
| GET | `/api/transactions/status/{status}` | Get transactions by status |
| GET | `/api/transactions/type/{type}` | Get transactions by type |
| GET | `/api/transactions/number?transactionNumber=...` | Get transaction by number |

---

## Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=UserServiceTest
mvn test -Dtest=UserControllerTest
```

### Generate Coverage Report
```bash
mvn clean test jacoco:report
# Report location: target/site/jacoco/index.html
```

### Test Coverage Goals
- **Minimum Coverage**: 70% (enforced by JaCoCo)
- **Target Coverage**: >85%

---

## Code Quality

### Checkstyle Validation
```bash
# Run checkstyle check
mvn checkstyle:check

# Generate checkstyle report
mvn checkstyle:checkstyle
# Report location: target/site/checkstyle.html
```

### Checkstyle Rules Applied
- **Code naming conventions** (packages, classes, methods, variables)
- **Line length limit**: Max 100 characters
- **Method complexity**: Max cyclomatic complexity
- **Documentation**: Javadoc for public classes and methods

---

## Configuration

### Application Properties (`application.properties`)

```properties
# Server Configuration
spring.application.name=business-api
server.port=8080

# Database Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.datasource.url=jdbc:h2:mem:businessdb
spring.datasource.username=sa

# Logging Configuration
logging.level.com.devops.businessapi=DEBUG
logging.level.org.hibernate.SQL=DEBUG

# Actuator Configuration
management.endpoints.web.exposure.include=health,metrics,info
```

### H2 Console Access
```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:businessdb
Username: sa
Password: (leave blank)
```

---

## Project Structure

```
business-api/
├── src/
│   ├── main/
│   │   ├── java/com/devops/businessapi/
│   │   │   ├── controller/           # REST Controllers
│   │   │   │   ├── UserController.java
│   │   │   │   ├── OrderController.java
│   │   │   │   └── TransactionController.java
│   │   │   ├── service/              # Business Logic
│   │   │   │   ├── UserService.java
│   │   │   │   ├── OrderService.java
│   │   │   │   └── TransactionService.java
│   │   │   ├── repository/           # Data Access
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── OrderRepository.java
│   │   │   │   └── TransactionRepository.java
│   │   │   ├── model/                # Domain Models
│   │   │   │   ├── User.java
│   │   │   │   ├── Order.java
│   │   │   │   └── Transaction.java
│   │   │   ├── exception/            # Exception Handling
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   ├── ResourceAlreadyExistsException.java
│   │   │   │   ├── ErrorResponse.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── BusinessApiApplication.java  # Entry Point
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-test.properties
│   └── test/
│       └── java/com/devops/businessapi/
│           ├── service/
│           │   ├── UserServiceTest.java
│           │   ├── OrderServiceTest.java
│           │   └── TransactionServiceTest.java
│           └── controller/
│               └── UserControllerTest.java
├── pom.xml
├── README.md
├── Dockerfile
└── .gitignore
```

---

## Logging

Logs are configured using **SLF4J with Logback**:

- **DEBUG**: Application trace logs (com.devops.businessapi)
- **INFO**: Important business events
- **WARN**: Warning messages
- **ERROR**: Error stack traces

View logs during application run:
```bash
mvn spring-boot:run
```

---

## Error Handling

### Error Response Format
```json
{
  "status": "404",
  "message": "User not found with ID: 999",
  "timestamp": "2026-01-19T10:30:45.123456",
  "path": "/api/users/999"
}
```

### Common HTTP Status Codes
- **200 OK**: Successful GET, PUT
- **201 Created**: Successful POST
- **204 No Content**: Successful DELETE
- **400 Bad Request**: Invalid input
- **404 Not Found**: Resource not found
- **409 Conflict**: Resource already exists
- **500 Internal Server Error**: Server error

---

## Dependencies

### Core
- **Spring Boot 3.2.1**: Web framework
- **Spring Data JPA**: ORM and data access
- **Spring Security**: Authentication/Authorization
- **Jakarta Validation**: Input validation

### Database
- **H2 Database**: In-memory database

### Testing
- **JUnit 5**: Testing framework
- **Mockito**: Mocking library
- **Spring Boot Test**: Integration testing

### Code Quality
- **Maven Checkstyle Plugin**: Code style validation
- **JaCoCo**: Code coverage measurement

### Logging
- **SLF4J**: Logging facade
- **Logback**: Logging implementation

---

## Continuous Integration/Deployment

### CI Pipeline Stages (GitHub Actions)
1. **Checkout**: Pull source code
2. **Setup Runtime**: Install Java 17
3. **Build**: `mvn clean compile`
4. **Checkstyle**: `mvn checkstyle:check`
5. **Unit Tests**: `mvn test`
6. **Code Coverage**: `mvn jacoco:report`
7. **Package**: `mvn package`
8. **Docker Build**: Build container image
9. **Image Scan**: Scan for vulnerabilities
10. **Registry Push**: Push to DockerHub

---

## Troubleshooting

### Port 8080 Already in Use
```bash
# Kill process using port 8080
lsof -ti:8080 | xargs kill -9

# Or use different port
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

### Maven Build Fails
```bash
# Clean Maven cache
mvn clean install -U

# Skip tests (not recommended)
mvn clean package -DskipTests
```

### H2 Console Not Accessible
```
Check in application.properties:
spring.h2.console.enabled=true
```

---

## Contributing

1. Create feature branch: `git checkout -b feature/new-feature`
2. Commit changes: `git commit -am 'Add new feature'`
3. Push to branch: `git push origin feature/new-feature`
4. Submit pull request

---

## License

This project is licensed under the MIT License.

---

## Contact & Support

For questions or issues, please contact the development team or open an issue in the repository.

---

**Last Updated**: 19 January 2026
**Version**: 1.0.0
