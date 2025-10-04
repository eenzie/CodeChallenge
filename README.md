# Bankdata Code Challenge

## Description
This application implements a solution for:
* Creating a bank account
* Listing of bank accounts
* Transfer of funds between accounts

### Solution
This is implemented through a simple backend API, focused on business logic and using Domain Driven Design. The implementation allows for choice of frontend GUI and database persistence.

## Technical 
The chosen tech stack is: <br>
* **Language**: <br>
Java 21 <br>
* **Framework**: <br>
Spring Boot 3.5.6 <br>
* **Build Tool**: <br>
Maven 3.14.0 <br>
* **Dependencies**: <br>
Spring Boot Starter Web <br>
Spring Boot Starter Test <br>
Lombok 1.18.42 <br>

Java 21 was chosen due to the certainty of compatible with the latest Spring Boot version.<br>
Spring Boot is a well documented and popular framework.<br>
Maven was chosen for compatibility and simplicity, I am still learning its benefits.<br>
Dependencies were chosen based on apparent common Spring Boot usage, I am still learning their benefits.

### Run
Run: `./mvnw spring-boot:run` <br>
Application runs on port 8080 context path `/accounts`

### API Endpoints
See the Postman collection at `postman/Bankdata.postman_collection.json` <br>
The collection contains examples for all endpoints

### Test
Unit tests for the Account domain is located in the `/test` directory

## Limitations
* No database persistence; all data is mocked and stored in memory.
* No frontend GUI; interactions are via API only (Postman collection provided for ease)
* No authentication or authorization is implemented

## Further development
Several aspects of the product that could be implemented to great advantage would include:
* A record keeping function should be implemented in order to facilitate account transaction logging and auditing
* Transaction management (Unit of Work and Read/Write management)
* Decentralised logging for error logging and statistics. Possibly with the use of Spring Boot Actuator.
* Testing could be extended to include architecture tests using ArchUnit to ensure the DDD dependencies/references are respected
* Custom exception handling could be beneficial for consistent error messaging and security
* Implementation of a Command Query Separation to improve scalability