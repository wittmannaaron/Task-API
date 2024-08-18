# Task Management API

## Overview

This is a Spring Boot application that provides a RESTful API for managing tasks. It allows users to create, read, update, and delete tasks, providing a simple yet effective task management system.

## Technologies Used

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (in-memory)
- Maven
- JUnit 5 for testing
- SpringDoc OpenAPI for API documentation

## Project Structure

The project follows a standard Spring Boot application structure:

```
src
├── main
│   ├── java
│   │   └── com
│   │       └── example
│   │           └── taskmanagement
│   │               ├── controller
│   │               ├── model
│   │               ├── repository
│   │               ├── service
│   │               └── TaskManagementApplication.java
│   └── resources
│       └── application.properties
└── test
    └── java
        └── com
            └── example
                └── taskmanagement
                    └── service
```

## Main Components

1. **TaskController**: Handles HTTP requests and responses for task operations.
2. **Task**: The entity class representing a task.
3. **TaskRepository**: JPA repository for database operations on tasks.
4. **TaskService**: Defines the business logic for task operations.
5. **TaskServiceImpl**: Implements the TaskService interface.

## Relationships

- The `TaskController` uses `TaskService` to perform operations.
- `TaskServiceImpl` implements `TaskService` and uses `TaskRepository` for data access.
- `TaskRepository` extends `JpaRepository` to provide CRUD operations for the `Task` entity.

## Building and Running the Application

1. Ensure you have Java 17 and Maven installed on your system.
   - To check Java version: `java -version`
   - To check Maven version: `mvn -version`

2. Clone the repository (if you haven't already):
   ```
   git clone <repository-url>
   cd task-management-api
   ```

3. Build the project:
   ```
   mvn clean install
   ```
   This command will compile the code, run tests, and package the application.

4. Run the application:
   ```
   mvn spring-boot:run
   ```
   The application will start and be available at `http://localhost:8080`.

5. Test the API:
   - Use a tool like cURL, Postman, or your web browser to interact with the API.
   - Example: To get all tasks, send a GET request to `http://localhost:8080/api/tasks`

6. Access the H2 Console (for database inspection):
   - Open a web browser and go to: `http://localhost:8080/h2-console`
   - Use these settings:
     - JDBC URL: `jdbc:h2:mem:taskdb`
     - Username: `sa`
     - Password: (leave blank)

7. View API Documentation:
   - Once the application is running, open a web browser and go to:
     `http://localhost:8080/swagger-ui.html`
   - This will show you all available endpoints and allow you to test them directly from the browser.

8. To stop the application:
   - Press `Ctrl + C` in the terminal where the application is running.

Note: This is a development setup using an in-memory H2 database. Data will be lost when the application is stopped. For a production environment, you would configure a persistent database.

## Testing

Run the tests using:
```
mvn test
```

This will execute the integration tests in `TaskControllerIntegrationTest`.

## Additional Notes

- The application uses an in-memory H2 database, so data will be lost when the application is restarted.
- Spring Boot DevTools is included for automatic restarts during development.
