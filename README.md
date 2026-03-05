# RestDemo

This project is a practice application built with **Spring Boot** to explore:

- ✅ Building REST APIs (CRUD operations for Course entity)
- ✅ Custom exception handling with `@ControllerAdvice` and @ExceptionHandler
- ✅ Unit testing with JUnit 5 and Mockito
- ✅ Integration testing with H2 in-memory database

### Features
- Create, read, update, and delete courses
- Custom exception `CourseNotFoundException`
- Global exception handler returning proper HTTP status codes
- Unit tests for service and controller layers
- Integration tests for repository and entity mapping

### Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 / MySQL
- JUnit 5
- Mockito
