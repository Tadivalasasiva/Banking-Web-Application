# Banking Web Application

A full-stack banking web application built using **Java 21, Spring Boot, PostgreSQL, and HTML, CSS, and JavaScript**. The application provides secure user authentication, account management, fund transfers, transaction tracking, and banking operations through a structured backend architecture.

## Overview

The Banking Web Application demonstrates the development of a banking system using Java and Spring Boot. It follows a layered backend architecture and uses PostgreSQL for persistent data storage.

The project focuses on backend development concepts, REST API design, authentication, database management, and reliable financial transaction handling.

## Features

- **User Authentication:** Registration and login with JWT-based authentication.
- **Account Management:** Account creation, account information, and account status management.
- **Fund Transfers:** Transfer funds between accounts.
- **Transaction Management:** Record and retrieve banking transactions.
- **Double-Entry Ledger:** Maintain corresponding debit and credit records for financial transactions.
- **Profile Management:** View and update user profile information.
- **OTP Verification:** Verification workflows using OTP.
- **Password Management:** Password change and password reset functionality.
- **Account Statements:** Generate downloadable PDF statements.
- **User Settings:** Manage account-related settings.
- **Admin Operations:** Administrative account and user management functionality.

## Technology Stack

| Component | Technology |
|---|---|
| Backend | Java 21 |
| Framework | Spring Boot |
| Frontend | HTML, CSS, JavaScript |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Authentication | Spring Security, JWT |
| Build Tool | Maven |
| API Testing | Postman |
| Backend IDE | IntelliJ IDEA |
| Frontend IDE | Visual Studio Code |

## Project Structure

```text
Banking-Web-Application/
│
├── bank forntend/
│   ├── index.html
│   ├── style.css
│   └── script.js
│
├── bank-backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/bank_backend/
│   │   │   │       ├── config/
│   │   │   │       ├── controller/
│   │   │   │       ├── dto/
│   │   │   │       ├── entity/
│   │   │   │       ├── exception/
│   │   │   │       ├── repository/
│   │   │   │       ├── security/
│   │   │   │       ├── seeder/
│   │   │   │       ├── service/
│   │   │   │       └── util/
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
└── .gitignore
```

## Architecture

The backend follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests and API responses.
- **Service Layer:** Contains application business logic.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Entity Layer:** Defines database entities and relationships.
- **DTO Layer:** Transfers data between frontend and backend.
- **Security Layer:** Handles authentication and authorization.
- **Exception Layer:** Provides centralized exception handling.

## Database

PostgreSQL is used as the relational database.

Spring Data JPA and Hibernate handle object-relational mapping and database interactions.

Financial amounts are handled using Java's `BigDecimal` to support accurate monetary calculations.

## Getting Started

### Prerequisites

Install the following:

- Java JDK 21
- PostgreSQL
- Git
- IntelliJ IDEA (recommended)
- Visual Studio Code (recommended)

### 1. Clone the repository

```bash
git clone https://github.com/Tadivalasasiva/Banking-Web-Application.git
```

### 2. Configure the database

Create a PostgreSQL database for the application.

Configure the database connection in:

```text
bank-backend/src/main/resources/application.properties
```

Use environment variables for database passwords, JWT secrets, email credentials, and third-party API credentials. Do not commit actual secrets.

### 3. Run the backend

Open a terminal inside the backend directory:

```bash
cd bank-backend
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Alternatively, run the main Spring Boot application class from IntelliJ IDEA.

### 4. Run the frontend

Open the `bank forntend` directory in Visual Studio Code.

Open `index.html` using the VS Code Live Server extension or another suitable local web server.

Ensure the frontend API configuration points to the running backend.

## API Testing

Postman can be used to test backend REST APIs, including authentication, account management, and transaction operations.

## Learning Outcomes

This project demonstrates practical implementation of:

- Java 21 and object-oriented programming.
- Spring Boot application development.
- RESTful API development.
- Spring Security and JWT authentication.
- PostgreSQL database integration.
- Spring Data JPA and Hibernate.
- Layered software architecture.
- DTO-based request and response handling.
- Financial transaction processing.
- Exception handling and API testing.

## Future Improvements

- Automated unit and integration testing.
- Enhanced transaction auditing.
- Improved API documentation.
- Additional banking security controls.
- Deployment and production configuration.

## Disclaimer

This project is developed for educational and portfolio purposes. It is not intended to be used as a production banking system or to process real financial transactions.

## Author

**Tadivalasa Siva**

GitHub: [@Tadivalasasiva](https://github.com/Tadivalasasiva)

Project Repository: [Banking-Web-Application](https://github.com/Tadivalasasiva/Banking-Web-Application)
