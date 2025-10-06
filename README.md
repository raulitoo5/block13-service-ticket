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

Clone the repository

``` sh
git clone https://gitlab.nfqsolutions.es/raul.cruz/block13-service-ticket.git
cd block13-service-ticket
git checkout feature/docker
```

In this project we have several versions.
First, in the feature/ticketsH2DB branch, we have the version without Docker, using H2 database and without using 
Eureka server
Then, in the feature/Docker branch I have the version with docker, Eureka server and using postgres database






