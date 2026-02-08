# Contact Management REST API

A simple Spring Boot REST API application for managing contacts. This is a basic CRUD (Create, Read, Update, Delete) project created for practicing and learning Spring Boot fundamentals. The application provides basic operations for contact information including name, email, and phone number.

## Features

- **CRUD Operations**: Create, Read, Update, and Delete contacts
- **Bulk Operations**: Retrieve multiple contacts by IDs
- **Data Validation**: Input validation using Jakarta Bean Validation
- **Exception Handling**: Comprehensive exception handling with custom error responses
- **Entity Mapping**: Automatic mapping between entities and DTOs using MapStruct
- **In-Memory Database**: H2 database for development and testing

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.0.2
- **Spring Data JPA**: For database operations
- **H2 Database**: In-memory database
- **MapStruct**: For entity-DTO mapping
- **Lombok**: For reducing boilerplate code
- **Jakarta Bean Validation**: For input validation
- **Maven**: Build tool

## Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use the included Maven Wrapper)
- Docker and Docker Compose (optional, for containerized deployment)

## Project Structure

```
src/
├── main/
│   ├── java/com/contact/
│   │   ├── controller/          # REST controllers
│   │   ├── service/            # Business logic layer
│   │   ├── dao/                 # Data access layer (repositories)
│   │   ├── entity/              # JPA entities
│   │   ├── dto/                 # Data Transfer Objects
│   │   └── exception/           # Custom exceptions and handlers
│   └── resources/
│       └── application.yml      # Application configuration
└── test/                        # Test files
```

## Setup Instructions

### Local Development

1. **Clone the repository** (if applicable) or navigate to the project directory

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

   Or use the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the application**:
   - API Base URL: `http://localhost:8080`
   - H2 Console: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: `password`

## API Endpoints

### Get All Contacts
```http
GET /contact/list
```

**Response**: List of all contacts

### Get Contact by ID
```http
GET /contact/{id}
```

**Parameters**:
- `id` (path): Contact ID

**Response**: Contact details

### Get Contacts by IDs
```http
GET /contact/list-by-ids?ids=1,2,3
```

**Parameters**:
- `ids` (query): Comma-separated list of contact IDs

**Response**: List of contacts matching the provided IDs

### Create Contact
```http
POST /contact/save
Content-Type: application/json
```

**Request Body**:
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "1234567890"
}
```

**Validation Rules**:
- `name`: Required, 5-20 characters
- `email`: Required, valid email format
- `phone`: Required

**Response**: Created contact with generated ID

### Update Contact
```http
PUT /contact/update/{id}
Content-Type: application/json
```

**Parameters**:
- `id` (path): Contact ID to update

**Request Body**:
```json
{
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "phone": "0987654321"
}
```

**Response**: Updated contact

### Delete Contact
```http
DELETE /contact/delete/{id}
```

**Parameters**:
- `id` (path): Contact ID to delete

**Response**: Deleted contact details

## Error Responses

The API returns structured error responses for various scenarios:

- **404 Not Found**: Contact not found
- **400 Bad Request**: Validation errors or contact already exists
- **500 Internal Server Error**: Unexpected server errors

### Example Error Response
```json
{
  "timestamp": "01-01-2024 12:00:00",
  "status": "NOT_FOUND",
  "message": "Contact not found with id 123",
  "path": "/contact/123"
}
```

## Docker Launch Instructions

To launch the application using Docker:

1. **Build the project first** (required for Docker):
   ```bash
   mvn clean package
   ```

2. **Navigate to the project directory** using Command Prompt or terminal

3. **Run Docker Compose**:
   ```bash
   docker-compose up --build
   ```

   This will:
   - Build the Docker image
   - Start the container
   - Expose the application on port 8080

4. **Access the application**:
   - API: `http://localhost:8080`
   - H2 Console: `http://localhost:8080/h2-console`

## Configuration

The application configuration is located in `src/main/resources/application.yml`:

- **Database**: H2 in-memory database
- **JPA**: Hibernate with auto-update DDL
- **H2 Console**: Enabled for development

## Testing

Run tests using Maven:
```bash
mvn test
```

## Development Notes

- This is a **simple practice project** for learning Spring Boot basics
- The application uses H2 in-memory database, so data is lost on application restart
- This project is **not production-ready** and is intended for educational purposes only
- For production use, you would need to:
  - Configure a persistent database (PostgreSQL, MySQL, etc.)
  - Add security (Spring Security)
  - Disable H2 console
  - Add proper error handling and logging
  - Implement proper transaction management

## Purpose

This project is a **simple CRUD application** designed for practicing Spring Boot concepts including:
- REST API development
- Spring Data JPA
- Exception handling
- DTO mapping
- Input validation

## License

This project is for educational and learning purposes only.
