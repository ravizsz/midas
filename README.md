# Real-Time Transaction Processing System

![Java](https://img.shields.io/badge/Java-17+-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![Kafka](https://img.shields.io/badge/Apache_Kafka-Event_Driven-black)
![License](https://img.shields.io/badge/License-MIT-yellow)

A high-performance transaction processing platform built during the JPMorgan Chase & Co. Software Engineering Virtual Experience Program.

This project simulates the core infrastructure behind modern digital banking systems, leveraging event-driven architecture to process financial transactions asynchronously and maintain accurate account balances in real time.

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
