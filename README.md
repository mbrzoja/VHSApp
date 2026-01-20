# VHS Rental Management System

A Spring Boot 4.0.1 REST API for managing VHS movie rentals with Java 21 LTS, JPA/Hibernate, and H2 in-memory database.

## Table of Contents

- [Prerequisites](#prerequisites)
- [Project Setup](#project-setup)
- [Building the Application](#building-the-application)
- [Running the Application](#running-the-application)
- [Database Access](#database-access)
- [API Endpoints](#api-endpoints)
- [Testing](#testing)
- [Project Structure](#project-structure)

## Prerequisites

- **Java 21 LTS** - The project is configured to run on Java 21. Download from [Oracle JDK 21](https://www.oracle.com/java/technologies/downloads/#java21)
- **Maven 3.9+** - For building the project (included via Maven wrapper `mvnw`)
- **Postman** (optional) - For API testing

## Project Setup

### 1. Navigate to Project Directory

```bash
cd c:\Users\Marin\Desktop\TN\VHS\VHSApp
```

### 2. Verify Java 21 Installation

```bash
java -version
```

Expected output should show Java 21.x.x

## Building the Application

### Using Maven Wrapper (Recommended)

```bash
# Set JAVA_HOME to Java 21
$env:JAVA_HOME='C:\Users\Marin\.jdk\jdk-21.0.8'

# Clean build
.\mvnw clean package -DskipTests
```

### Build Output

A successful build will create:
- `target/demo-0.0.1-SNAPSHOT.jar` - Executable Spring Boot JAR
- All dependencies resolved via Maven

## Running the Application

### Start the Server

```bash
$env:JAVA_HOME='C:\Users\Marin\.jdk\jdk-21.0.8'
cd c:\Users\Marin\Desktop\TN\VHS\VHSApp
java -jar .\target\demo-0.0.1-SNAPSHOT.jar
```

### Expected Output

```
2026-01-20T21:13:38.450+01:00  INFO [main] com.example.VHS.VHSApp : Starting VHSApp v0.0.1-SNAPSHOT
2026-01-20T21:13:47.103+01:00  INFO [main] o.s.boot.tomcat.TomcatWebServer : Tomcat started on port 8080
2026-01-20T21:13:47.117+01:00  INFO [main] com.example.VHS.VHSApp : Started VHSApp in 9.479 seconds
```

**Server is running on:** `http://localhost:8080`

### Sample Data

The application automatically initializes with sample data:
- 2 Users: "Alice Johnson" (alice@example.com), "Bob Smith" (bob@example.com)
- 3 VHS Movies: "The Matrix" (1999), "Inception" (2010), "Interstellar" (2014)

## Database Access

### H2 Web Console

Access the H2 database console at:
```
http://localhost:8080/h2-console
```

**Connection Details:**
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** (leave empty)

**Available Tables:**
- `app_user` - User information (id, name, email)
- `app_vhs` - VHS movie catalog (id, title, genre, release_year)
- `app_rental` - Rental records (id, user_id, vhs_id, rental_date, due_date, return_date)

## API Endpoints

### Health Check
```
GET /ping
```
Response: `Hello, WORLD!`

### Users
```
GET /api/users
```
Returns list of all users

### VHS Movies
```
GET /api/vhs
```
Returns list of all available VHS movies

### Rentals

#### Get All Rentals
```
GET /api/rentals
```
Returns list of all rentals (active and returned)

#### Rent a VHS
```
POST /api/rentals/rent
Content-Type: application/json

{
  "userId": 1,
  "vhsId": 1
}
```

**Success Response (200):**
```json
{
  "id": 1,
  "user": { "id": 1, "name": "Alice Johnson", "email": "alice@example.com" },
  "vhs": { "id": 1, "title": "The Matrix", "genre": "Sci-Fi", "releaseYear": 1999 },
  "rentalDate": "2026-01-20",
  "dueDate": "2026-01-27",
  "returnDate": null
}
```

**Error Responses:**
- `400 Bad Request` - VHS already rented, VHS not found
- `404 Not Found` - User not found
- `400 Bad Request` - Validation error (missing required fields)

#### Return a VHS
```
POST /api/rentals/{rentalId}/return
```

**Success Response (200):**
Returns the rental record with `returnDate` populated

**Error Responses:**
- `400 Bad Request` - VHS already returned
- `404 Not Found` - Rental not found

## Testing

### Unit Tests

Run all tests with coverage:

```bash
$env:JAVA_HOME='C:\Users\Marin\.jdk\jdk-21.0.8'
.\mvnw clean test
```

**Test Suite:** `RentalServiceTest` (7 comprehensive tests)
- ✅ Successful rental creation
- ✅ Prevent duplicate rentals (same VHS cannot be rented twice)
- ✅ Handle non-existent VHS
- ✅ Handle non-existent user
- ✅ Successful VHS return
- ✅ Prevent re-returning already returned VHS
- ✅ Re-rent VHS after return

### Postman Collection

1. Import the provided Postman collection: `VHS-Rental-API.postman_collection.json`
2. Update the `baseUrl` variable to `http://localhost:8080` (default)
3. Run the included request examples:
   - GET all users/VHS/rentals
   - POST new rental (success case)
   - POST new rental (error cases: invalid user, invalid VHS, already rented)
   - POST return VHS (success & error cases)

### Manual Testing Examples

**Test 1: Successful Rental**
```bash
curl -X POST http://localhost:8080/api/rentals/rent \
  -H "Content-Type: application/json" \
  -d '{"userId": 1, "vhsId": 1}'
```

**Test 2: Validation Error (Missing Field)**
```bash
curl -X POST http://localhost:8080/api/rentals/rent \
  -H "Content-Type: application/json" \
  -d '{"userId": 1}'
```
Expected: 400 with validation error message

**Test 3: Business Logic Error (Already Rented)**
```bash
curl -X POST http://localhost:8080/api/rentals/rent \
  -H "Content-Type: application/json" \
  -d '{"userId": 2, "vhsId": 1}'
```
(After first rental) Expected: 400 "VHS is already rented"

## Project Structure

```
VHSApp/
├── src/
│   ├── main/java/com/example/VHS/
│   │   ├── VHSApp.java                 # Spring Boot entry point
│   │   ├── controller/
│   │   │   ├── UserController.java
│   │   │   ├── VhsController.java
│   │   │   └── RentalController.java
│   │   ├── service/
│   │   │   └── RentalService.java      # Business logic
│   │   ├── model/
│   │   │   ├── User.java
│   │   │   ├── VHS.java
│   │   │   └── Rental.java
│   │   ├── repository/
│   │   │   ├── UserRepository.java
│   │   │   ├── VhsRepository.java
│   │   │   └── RentalRepository.java
│   │   ├── exception/
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   ├── BadRequestException.java
│   │   │   └── ResourceNotFoundException.java
│   │   ├── dto/
│   │   │   └── RentalRequest.java
│   │   └── config/
│   │       └── DataInitializer.java    # Sample data setup
│   ├── main/resources/
│   │   └── application.properties      # Spring Boot configuration
│   └── test/java/com/example/VHS/
│       └── service/
│           └── RentalServiceTest.java  # Unit tests
├── pom.xml                              # Maven configuration
├── mvnw                                 # Maven wrapper (Linux/Mac)
├── mvnw.cmd                             # Maven wrapper (Windows)
└── VHS-Rental-API.postman_collection.json
```

## Technology Stack

- **Framework:** Spring Boot 4.0.1
- **Java Version:** 21 LTS (21.0.8)
- **ORM:** Hibernate 7.2.0.Final
- **Database:** H2 (in-memory)
- **Build Tool:** Maven 3.9+
- **Web Server:** Tomcat 11.0.15
- **Validation:** Jakarta Bean Validation
- **Testing:** JUnit 5

## Configuration

### application.properties

Key configurations:
```properties
server.port=8080
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## Troubleshooting

**Issue: "Java 21 not found"**
- Verify JAVA_HOME is set correctly: `echo $env:JAVA_HOME`
- Check Java installation: `java -version`

**Issue: Port 8080 already in use**
- Kill existing process: `Get-Process java | Stop-Process -Force`
- Or change port in `application.properties`: `server.port=8081`

**Issue: Maven build fails**
- Clear Maven cache: `.\mvnw clean`
- Update Maven: `.\mvnw -v`

## Next Steps

1. Start the application following [Running the Application](#running-the-application)
2. Access H2 console at `http://localhost:8080/h2-console`
3. Import Postman collection and test endpoints
4. Run unit tests to verify functionality
5. Explore the codebase in `src/main/java/com/example/VHS/`

---

**Contact:** For questions about the setup or API, refer to the inline code documentation and Postman collection descriptions.
