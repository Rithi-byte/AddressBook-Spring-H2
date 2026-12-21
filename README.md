# AddressBook-Spring-H2

Address Book App using Java 21 and Spring Boot, built in layers:
controller, service, DTO and model. Data is stored in a list for now.

## Branches
- main: README only
- develop: all completed use cases
- feature/s1-uc1-project-setup: Section 1 UC1, Spring project setup with H2
- feature/s1-uc2-rest-controller: Section 1 UC2, REST controller with ResponseEntity
- feature/s2-uc1-dto-model: Section 2 UC1, DTO and Model
- feature/s2-uc2-service-layer: Section 2 UC2, Services Layer with @Autowired
- feature/s2-uc3-local-list: Section 2 UC3, store data in a list

## REST calls
- GET /addressbook/
- GET /addressbook/get/{id}
- POST /addressbook/create
- PUT /addressbook/update/{id}
- DELETE /addressbook/delete/{id}
