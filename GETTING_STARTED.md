# Hot Wheels Collection Management System - Getting Started

## System Requirements
- Java 21+ (JDK)
- MySQL 8.0+
- Gradle 9.4+

## Setup Instructions

### 1. Database Setup
```sql
-- Create database
CREATE DATABASE IF NOT EXISTS library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- The application will automatically create the hotwheels table
-- using JPA Hibernate DDL auto-update feature
```

### 2. Application Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=root
spring.datasource.password=123456
```

### 3. Build the Application
```bash
./gradlew build
```

### 4. Run the Application
```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

## API Endpoints

### Get All Hot Wheels
```bash
curl http://localhost:8080/api/hotwheels
```

### Get Hot Wheel by ID
```bash
curl http://localhost:8080/api/hotwheels/1
```

### Create a New Hot Wheel
```bash
curl -X POST http://localhost:8080/api/hotwheels \
  -H "Content-Type: application/json" \
  -d '{
    "model": "Ferrari F40",
    "collection": "Collectors Edition",
    "year": 1987,
    "condition": "CARDED_MINT",
    "isDeleted": false
  }'
```

### Update a Hot Wheel (Full)
```bash
curl -X PUT http://localhost:8080/api/hotwheels/1 \
  -H "Content-Type: application/json" \
  -d '{
    "model": "Ferrari F40",
    "collection": "Collectors Edition",
    "year": 1987,
    "condition": "LOOSE_SCRATCHED",
    "isDeleted": false
  }'
```

### Partial Update
```bash
curl -X PATCH http://localhost:8080/api/hotwheels/1 \
  -H "Content-Type: application/json" \
  -d '{
    "condition": "BEATER"
  }'
```

### Delete a Hot Wheel
```bash
curl -X DELETE http://localhost:8080/api/hotwheels/1
```

## Project Structure
```
PTIT_CNTT3_IT211_Session13_MiniProject_Library/
├── src/
│   ├── main/
│   │   ├── java/com/example/miniproject/
│   │   │   ├── MiniProjectApplication.java
│   │   │   ├── controller/HotwheelController.java
│   │   │   ├── service/
│   │   │   │   ├── HotwheelService.java
│   │   │   │   └── impl/HotwheelServiceImpl.java
│   │   │   ├── entity/
│   │   │   │   ├── Hotwheel.java
│   │   │   │   └── Condition.java
│   │   │   ├── repository/HotwheelRepository.java
│   │   │   ├── exception/
│   │   │   │   ├── HotwheelNotFoundException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── aspect/HotwheelServiceAspect.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── logback-spring.xml
│   └── test/
│       └── java/com/example/miniproject/
│           ├── MiniProjectApplicationTests.java
│           ├── service/HotwheelServiceTest.java
│           └── controller/HotwheelControllerTest.java
├── build.gradle
├── gradlew
├── gradlew.bat
└── CONVERSION_SUMMARY.md
```

## Testing

### Run All Tests
```bash
./gradlew test
```

### Run Specific Test Class
```bash
./gradlew test --tests HotwheelServiceTest
./gradlew test --tests HotwheelControllerTest
```

## Logs
Application logs are stored in:
- Console output
- `logs/library-app.log`

## Hot Wheels Condition Enum
- **CARDED_MINT** - Perfect condition, still in original packaging
- **LOOSE_SCRATCHED** - Removed from packaging, slight wear/scratches
- **BEATER** - Used condition, significant wear

## Troubleshooting

### Database Connection Error
- Ensure MySQL is running
- Check credentials in `application.properties`
- Verify database exists

### Port Already in Use
- Change port in `application.properties`: `server.port=8080`

### Build Issues
- Clean build: `./gradlew clean build`
- Check Java version: `java -version` (should be 21+)

## Dependencies
- Spring Boot 3.5.0
- Spring Data JPA
- MySQL Driver
- Lombok
- Spring AOP
- JUnit 5 (Jupiter)
- Mockito
- Spring Test

## Future Enhancements
- Search and filter hot wheels by condition, year, or collection
- Pagination support
- Bulk operations
- Image attachment for hot wheels
- User ratings and reviews

