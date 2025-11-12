# FoodWasteManager (scaffold)

Minimal Spring Boot (Java 17) MVC application scaffold (no REST API) built with:
- Spring Boot (starter-web, thymeleaf, data-jpa, security)
- MySQL (configure in application.properties)
- Thymeleaf templates and Bootstrap CDN

## How to run
1. Update `src/main/resources/application.properties` with your MySQL credentials and DB name.
2. Create database: `CREATE DATABASE foodwaste_db;`
3. Build and run:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```
4. Visit `http://localhost:8080`

## Notes
- This scaffold provides core entities, repositories, controllers and templates.
- Security and user details service are simplified and need wiring/cleanup for production.
- Customize role-based redirects, set donor/ngo from authenticated user, and improve validation.
