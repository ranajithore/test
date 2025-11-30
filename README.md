# COVID-19 REST API - Spring Boot Application

A Spring Boot REST API application for managing COVID-19 data across different countries. This application provides endpoints to retrieve, create, and analyze COVID-19 statistics.

## Project Overview

This is a Java Spring Boot application that implements RESTful endpoints for COVID-19 data management. The application uses:
- **Spring Boot 3.1.5**
- **Java 17**
- **Spring Data JPA** for database operations
- **H2 Database** for in-memory data storage
- **Maven** for dependency management

## Features

- ✅ CRUD operations for COVID-19 data
- ✅ Retrieve COVID entry by ID
- ✅ Get top 5 entries sorted by field (death, active, recovered)
- ✅ Calculate total statistics by field
- ✅ Custom exception handling
- ✅ Comprehensive unit tests
- ✅ Health check endpoints

## API Endpoints

### 1. Get All COVID Entries
```
GET /covid
Response: 200 OK
Returns: List of all COVID entries
```

### 2. Get COVID Entry by ID
```
GET /covid/{id}
Response: 200 OK if found, 404 NOT FOUND if not exists
Returns: COVID entry with the given ID
```

### 3. Create New COVID Entry
```
POST /covid
Request Body: COVID JSON object
Response: 201 CREATED
Returns: Created COVID entry
```

### 4. Get Top 5 Entries by Field
```
GET /covid/top5?by={field}
Parameters: by = death | active | recovered
Response: 200 OK, 400 BAD_REQUEST for invalid field
Returns: Top 5 COVID entries sorted by the specified field in descending order
Example: /covid/top5?by=death returns top 5 entries with highest deaths
```

### 5. Get Total Statistics by Field
```
GET /covid/total?by={field}
Parameters: by = death | active | recovered
Response: 200 OK, 400 BAD_REQUEST for invalid field
Returns: Total sum of the specified field
Example: /covid/total?by=active returns total active cases
```

### 6. Health Check Endpoints
```
GET /health
GET /ready
Response: 200 OK
```

## Data Model

### COVID Entity
```json
{
  "id": 1,
  "country": "MyCountry",
  "active": 3574,
  "death": 45,
  "recovered": 7000
}
```

**Fields:**
- `id` (Long): Unique identifier (auto-generated)
- `country` (String): Country name
- `active` (Integer): Number of active cases
- `death` (Integer): Number of deaths
- `recovered` (Integer): Number of recovered cases

## Exception Handling

The application includes custom exceptions:

1. **BadRequestException** (400): Invalid request parameters
2. **ElementNotFoundException** (404): COVID entry not found
3. **ElementWithSameIdAlreadyExistsException** (400): Duplicate ID conflict

## Project Structure

```
hackerrank/
├── src/
│   ├── main/
│   │   ├── java/com/hackerrank/api/
│   │   │   ├── Application.java           # Main Spring Boot application
│   │   │   ├── controller/
│   │   │   │   ├── CovidController.java   # REST controller for COVID endpoints
│   │   │   │   └── HealthController.java  # Health check endpoints
│   │   │   ├── service/
│   │   │   │   └── CovidService.java      # Business logic layer
│   │   │   ├── repository/
│   │   │   │   └── CovidRepository.java   # JPA repository interface
│   │   │   ├── model/
│   │   │   │   └── Covid.java             # Entity model
│   │   │   └── exception/
│   │   │       ├── BadRequestException.java
│   │   │       ├── ElementNotFoundException.java
│   │   │       └── ElementWithSameIdAlreadyExistsException.java
│   │   └── resources/
│   │       ├── application.yml            # Application configuration
│   │       └── data.sql                   # Initial data script
│   └── test/
│       └── java/com/hackerrank/api/
│           ├── CovidControllerTest.java   # Controller unit tests
│           ├── CovidServiceTest.java      # Service unit tests
│           └── CovidIntegrationTest.java  # Integration tests
├── pom.xml                                # Maven dependencies
└── README.md                              # This file
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Installation & Setup

1. **Clone or navigate to the project directory:**
   ```bash
   cd /Users/ranajithore/vscode/hackerrank
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **The application will start on:**
   ```
   http://localhost:8080
   ```

## Running Tests

Execute all unit tests:
```bash
mvn test
```

Execute specific test class:
```bash
mvn test -Dtest=CovidServiceTest
```

## Sample Data

The application comes pre-loaded with sample data (defined in `data.sql`):

| ID | Country   | Active | Death | Recovered |
|----|-----------|--------|-------|-----------|
| 1  | country1  | 20     | 1     | 2         |
| 2  | country2  | 99     | 6     | 5         |
| 3  | country3  | 99     | 3     | 1         |
| 4  | country4  | 60     | 7     | 2         |
| 5  | country5  | 60     | 6     | 6         |
| 6  | country6  | 550    | 2     | 77        |
| 7  | country7  | 670    | 4     | 88        |

## Example API Calls

### Using curl:

**Get all COVID entries:**
```bash
curl http://localhost:8080/covid
```

**Get COVID entry by ID:**
```bash
curl http://localhost:8080/covid/1
```

**Create new COVID entry:**
```bash
curl -X POST http://localhost:8080/covid \
  -H "Content-Type: application/json" \
  -d '{"country":"country8","active":100,"death":5,"recovered":10}'
```

**Get top 5 by deaths:**
```bash
curl http://localhost:8080/covid/top5?by=death
```

**Get total active cases:**
```bash
curl http://localhost:8080/covid/total?by=active
```

## Database Access

The H2 console is enabled for database inspection:

**URL:** http://localhost:8080/h2-console

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

## Technology Stack

- **Framework:** Spring Boot 3.1.5
- **Language:** Java 17
- **Build Tool:** Maven
- **Database:** H2 (in-memory)
- **ORM:** Spring Data JPA / Hibernate
- **Testing:** JUnit 5, Mockito, Spring Test

## Development

### Adding New Endpoints

1. Add method to `CovidService.java`
2. Add corresponding endpoint in `CovidController.java`
3. Write unit tests in `CovidServiceTest.java` and `CovidControllerTest.java`

### Database Configuration

Modify `application.yml` to change database settings, port, or other configurations.

## Notes

- The application uses an in-memory H2 database, so data is reset on restart
- All dates and artificial data are for demonstration purposes only
- The API follows REST best practices with appropriate HTTP status codes

## License

This project is part of a HackerRank coding challenge.

## Author

Built as a Spring Boot REST API demonstration project.
