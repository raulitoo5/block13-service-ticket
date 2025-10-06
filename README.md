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
Utilites: MapStruct, Postman (testing endpoint), lombok, Eureka, FeignClient, Docker, docker-compose

## 📋 Prerequisites
Before running the project, make sure you have installed:

- Java 17 or higher ✅

_- Maven ✅

- Docker and Docker Compose (essential for networking) ✅

- DBeaver or similar PostgreSQL client (Optional, for database access) ✅

- Docker

- Postgres SQL_

- Postman or swagger for testing REST endpoints ✅

- Optional: Dbeaver as database manager


## 💻 Installation

``` sh
git clone https://gitlab.nfqsolutions.es/raul.cruz/block13-eureka-naming-server.git
cd block13-eureka-naming-server
git checkout develop
 ```


Build and run the application

 ``` sh
docker-compose up --build
 ```

The applications will starts at:
- http://localhost:8761/ (eureka server)
- http://localhost:8082 (microservice trip-client)
- http://localhost:8081 (tickets microservice)

- Swagger endpoints(microservice trip-client): http://localhost:8082/swagger-ui/index.html#/
- Swagger endpoints(tickets microservice): http://localhost:8081/swagger-ui/index.html#/

To access to database data you can do it throught Database section in intellij or downloading Dbeaver database manager
To acces tickets database you need to configure it with the next data:
 - URL: jdbc:postgresql://localhost:5432/ticketsDb
 - PORT: 5432
 - User: sa
 - Password: pass

To acces trip and clients database you need to configure it with the next data:
- URL: jdbc:postgresql://localhost:5431/springCloudDb
- PORT: 5431
- User: sa
- Password: pass


