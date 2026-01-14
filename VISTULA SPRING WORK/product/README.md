Project Structure
api: Contains the REST Controllers for handling HTTP requests.

service: Contains business logic and DTO mapping.

domain: Contains the Product entity (JPA/Database model).

repository: Interface for database communication using Spring Data JPA.

support: Contains Data Transfer Objects (DTOs) and Exception Handlers.

Technologies Used
Spring Data JPA & H2: For database management.

Lombok: To reduce boilerplate code (Getters/Setters).

Springdoc OpenAPI (Swagger): For interactive API documentation.

Database View: Visit http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb) to see the database tables.