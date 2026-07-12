<<<<<<< HEAD
# Real-Time Transaction Processing System
=======
\# JPMorgan Chase Midas Core
>>>>>>> a0c5aa6 (docs: add comprehensive project documentation)

![Java](https://img.shields.io/badge/Java-17+-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![Kafka](https://img.shields.io/badge/Apache_Kafka-Event_Driven-black)
![License](https://img.shields.io/badge/License-MIT-yellow)

A high-performance transaction processing platform built during the JPMorgan Chase & Co. Software Engineering Virtual Experience Program.

<<<<<<< HEAD
This project simulates the core infrastructure behind modern digital banking systems, leveraging event-driven architecture to process financial transactions asynchronously and maintain accurate account balances in real time.
=======
A Spring Boot based transaction processing system built during the JPMorgan Chase Software Engineering Virtual Experience Program.



This project demonstrates real-time transaction processing using Kafka, persistent data storage with H2 Database, and REST API based balance management.



\---



\# 🚀 Project Setup



\## Prerequisites



Before running the project, ensure you have:



\- Java 17+

\- Maven

\- Git

\- Docker (optional)



\---



\## Clone Repository



```bash

git clone https://github.com/ravizsz/forage-midas.git

cd forage-midas

```



\---



\## Build Project



Using Maven Wrapper:



```bash

.\\mvnw clean install

```



\---



\## Run Application



```bash

.\\mvnw spring-boot:run

```



Application starts at:



```text

http://localhost:8080

```



\---



\# ⚡ Kafka Integration



The application uses Apache Kafka for real-time transaction event processing.



\## Architecture Flow



```text

Transaction Producer

&#x20;         |

&#x20;         v

&#x20;    Kafka Topic

&#x20;         |

&#x20;         v

&#x20;Transaction Consumer

&#x20;         |

&#x20;         v

&#x20;Balance Processing Engine

```



\### Kafka Features



\* Event-driven transaction processing

\* Real-time message consumption

\* Automatic balance calculation

\* Asynchronous communication



\*\*Kafka Topic\*\*



```text

trader-updates

```



\---



\# 🗄️ H2 Database Integration



The project uses H2 Database with Spring Data JPA for storing user information and balances.



\### Database Features



\* User record persistence

\* Balance management

\* Hibernate ORM integration

\* Automatic schema generation



\*\*Configuration\*\*



```text

src/main/resources/application.properties

```



\*\*Example\*\*



```properties

spring.datasource.url=jdbc:h2:mem:testdb

spring.jpa.hibernate.ddl-auto=update

```



\---



\# 🔌 REST API Integration



The application integrates external REST services for transaction incentive calculation.



\## Incentive Processing Flow



```text

Transaction Event

&#x20;       |

&#x20;       v

&#x20;REST API Request

&#x20;       |

&#x20;       v

&#x20;Incentive Service

&#x20;       |

&#x20;       v

&#x20;Balance Update

```



Implemented using:



\* Spring RestTemplate

\* JSON communication

\* Exception handling

\* External API integration



\---



\# 🌐 REST API Controller



The project provides REST endpoints for retrieving user balances.



\## Balance API



\### Endpoint



```text

GET /balance?userId={id}

```



\### Example Request



```text

http://localhost:8080/balance?userId=1

```



\### Example Response



```json

{

&#x20; "amount": 1391.45

}

```



\---



\# 🏗️ System Architecture



```text

&#x20;                   Kafka

&#x20;                     |

&#x20;                     |

&#x20;            Transaction Consumer

&#x20;                     |

&#x20;         +-----------+-----------+

&#x20;         |                       |

&#x20;         v                       v

&#x20;    H2 Database          Incentive REST API

&#x20;         |

&#x20;         |

&#x20;         v

&#x20;Balance REST Controller

&#x20;         |

&#x20;         v

&#x20;       Client

```



\---



\# 🛠️ Tech Stack



| Technology      | Purpose               |

| --------------- | --------------------- |

| Java 17         | Backend Development   |

| Spring Boot     | Application Framework |

| Spring Data JPA | Database Layer        |

| Apache Kafka    | Event Streaming       |

| H2 Database     | Data Persistence      |

| REST API        | Service Communication |

| Maven           | Build Management      |



\---



\# 📌 Project Highlights



\* Built an event-driven transaction processing system

\* Implemented Kafka-based messaging architecture

\* Integrated REST API communication

\* Added database persistence using JPA/Hibernate

\* Developed REST controller for balance queries

\* Followed clean Spring Boot application architecture



\---



\# 📂 Project Structure



```text

src

&#x20;└── main

&#x20;    ├── java

&#x20;    │    └── com.jpmc.midascore

&#x20;    │          ├── component

&#x20;    │          ├── controller

&#x20;    │          ├── entity

&#x20;    │          ├── foundation

&#x20;    │          └── repository

&#x20;    │

&#x20;    └── resources

&#x20;         └── application.properties

```



\---



\# 🧪 Testing



Run tests using:



```bash

.\\mvnw clean test

```



Successful execution should display:



```text

BUILD SUCCESS

```



\---



\# 📦 Submission Validation



```texts

TaskFiveTests

Tests run: 1

Failures: 0

Errors: 0

Skipped: 0



BUILD SUCCESS

```



\---



Built with ☕ Java | Spring Boot | Kafka | H2 | REST APIs


>>>>>>> a0c5aa6 (docs: add comprehensive project documentation)

---

## Overview

The system consumes transaction events through Apache Kafka, validates sender and recipient accounts, updates balances, and exposes account data through REST APIs. The architecture mirrors real-world financial systems where scalability, reliability, and asynchronous processing are critical.

### Key Features

* Real-time transaction processing using Apache Kafka
* Event-driven architecture for asynchronous communication
* Automated account balance updates
* REST API endpoints for balance retrieval
* Spring Boot backend with dependency injection
* H2 in-memory database integration
* JSON-based transaction serialization and deserialization
* Repository-based data access layer

---

## Tech Stack

* Java
* Spring Boot
* Apache Kafka
* Spring Data JPA
* H2 Database
* Maven
* REST APIs

---

## Architecture

```text
Client/Producer
      │
      ▼
 Apache Kafka
      │
      ▼
Transaction Consumer
      │
      ▼
 H2 Database
      │
      ▼
 Balance REST API
```

---

## Installation & Setup

### Prerequisites

Make sure the following tools are installed:

* Java 17+
* Apache Maven 3.8+
* Git
* Apache Kafka
* Zookeeper

### Clone the Repository

```bash
git clone https://github.com/ravizsz/midas.git
cd midas
```

### Build the Project

```bash
mvn clean install
```

### Start Kafka

Start Zookeeper:

```bash
zookeeper-server-start.sh config/zookeeper.properties
```

Start Kafka Broker:

```bash
kafka-server-start.sh config/server.properties
```

### Run the Application

```bash
mvn spring-boot:run
```

Application endpoint:

```text
http://localhost:33400
```

### Run Tests

```bash
mvn test
```

---

## API Example

Retrieve a user's balance:

```http
GET /balance?id=1
```

Example Response:

```json
{
  "id": 1,
  "balance": 1200.23
}
```

---

## Example Transaction Flow

1. A transaction event is produced to Kafka.
2. The Transaction Consumer listens for incoming events.
3. Sender and recipient accounts are validated.
4. Account balances are updated in the database.
5. Updated balances are exposed through REST APIs.

---

## Learning Outcomes

* Implemented asynchronous message-driven systems
* Worked with Kafka producers and consumers
* Designed scalable backend services using Spring Boot
* Applied repository patterns for data persistence
* Built and tested RESTful APIs
* Explored event-driven financial transaction workflows
* Gained hands-on experience with distributed systems concepts

---

## Project Highlights

* Built a Kafka-powered transaction pipeline
* Processed account transfers between multiple users
* Maintained transactional balance consistency
* Developed a modular and extensible backend architecture
* Implemented real-time event consumption and processing

---

## Repository Structure

```text
src/main/java
├── component
├── config
├── controller
├── repository
├── entity
└── foundation
```

---

## Future Improvements

* Transaction validation rules
* Insufficient balance protection
* PostgreSQL integration
* Docker containerization
* Monitoring and observability
* Authentication and authorization
* Transaction audit logs
* Cloud deployment

---

## License

Licensed under the MIT License.
