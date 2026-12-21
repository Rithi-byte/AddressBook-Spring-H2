# AddressBook-Spring-H2

Address Book App using Java 21 and Spring Boot, built in layers:
controller, service, DTO and model. Data is stored in a list for now.
Uses Lombok, logging with profiles (dev, staging, prod), validation and exception handlers.

## Branches
- main: README only
- develop: all completed use cases
- feature/s1-uc1-project-setup: Section 1 UC1, Spring project setup with H2
- feature/s1-uc2-rest-controller: Section 1 UC2, REST controller with ResponseEntity
- feature/s2-uc1-dto-model: Section 2 UC1, DTO and Model
- feature/s2-uc2-service-layer: Section 2 UC2, Services Layer with @Autowired
- feature/s2-uc3-local-list: Section 2 UC3, store data in a list
- feature/s3-uc1-lombok: Section 3 UC1, Lombok for getters and setters
- feature/s3-uc2-logging: Section 3 UC2, logging with @Slf4j
- feature/s3-uc3-profiles: Section 3 UC3, dev, staging and prod settings
- feature/s3-uc4-db-env-variables: Section 3 UC4, database settings from environment variables
- feature/s4-uc1-name-validation: Section 4 UC1, name validation
- feature/s4-uc2-validation-errors: Section 4 UC2, friendly validation errors
- feature/s4-uc3-id-not-found: Section 4 UC3, friendly error for an unknown id

## REST calls
- GET /addressbook/
- GET /addressbook/get/{id}
- POST /addressbook/create
- PUT /addressbook/update/{id}
- DELETE /addressbook/delete/{id}

## Profiles
- dev (default): debug logs on the console, H2 console at /h2-console
- staging: info logs on the console and in logs/
- prod: warnings and app info logs in logs/ only

staging and prod need the environment variables DB_URL, DB_USERNAME and DB_PASSWORD.
