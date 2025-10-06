# 13. Spring Cloud
    This project implements a microservice architecture using Spring Boot and Spring Cloud to manage ticket
    sales/reservations, customer information, and available trips. The orchestration and service discovery are handled via
    Docker Compose and Eureka.

## 🛠️ Technologies Used
Framework: Spring Boot
Build tool: Maven
Language: Java 17
API: Spring security
JWT Library: jjwt
Database: H2 In-Memory Database
Utilites: MapStruct, Postman (testing endpoint), lombok, Eureka, FeignClient

## 📋 Prerequisites
Before running the project, make sure you have installed:

- Java 17 or higher ✅

- Maven ✅

- Docker and Docker Compose (essential for networking) ✅

- DBeaver or similar PostgreSQL client (Optional, for database access) ✅

- Optional: Postman or swagger for testing REST endpoints ✅


## 💻 Installation
For this project you also need to install two more projects, block13-service-management and block13-eureka-naming-server
Clone the repositories

``` sh
git clone https://gitlab.nfqsolutions.es/raul.cruz/block13-eureka-naming-server.git
cd block13-eureka-naming-server
git checkout develop
 ``` 

``` sh
git clone https://gitlab.nfqsolutions.es/raul.cruz/block13-service-ticket.git
cd block13-service-ticket
git checkout feature/ticketsH2DB
 ```

``` sh
git clone https://gitlab.nfqsolutions.es/raul.cruz/block13-service-management.git
cd block13-service-management
git checkout developH2
 ```

You need to run this orders in all projects.
The first project you must run is block13-eureka-naming-server because it is the Eureka server.
If you run any other project without running it previously, it will not run.

Build the projects
 ``` sh
mvn clean install
```

Run the applications

 ``` sh
mvn spring-boot:run
 ```

The applications will starts at:
- http://localhost:8761/ (eureka server)
- http://localhost:8080 (microservice trip-client)
- http://localhost:8081 (tickets microservice)

- H2 Console (microservice trip-client): http://localhost:8080/h2-console
- H2 Console (tickets microservice): http://localhost:8081/h2-console

- Swagger endpoints(microservice trip-client): http://localhost:8080/swagger-ui/index.html#/
- Swagger endpoints(tickets microservice): http://localhost:8081/swagger-ui/index.html#/


