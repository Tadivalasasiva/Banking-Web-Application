# Banking Web Application

A full-stack banking web application developed using **Java 21, Spring Boot, PostgreSQL, Spring Security, JWT, HTML, CSS, and JavaScript**. The project demonstrates backend development, secure authentication, database management, and banking transaction processing.

## Overview

The Banking Web Application provides a digital banking experience with user authentication, account management, fund transfers, transaction tracking, and other banking-related operations.

The backend follows a layered architecture using Spring Boot, while PostgreSQL handles persistent data storage.

## Features

- **User Authentication:** Secure registration and login using JWT authentication.
- **Account Management:** Manage banking account information.
- **Fund Transfers:** Transfer funds between accounts.
- **Transaction Management:** Record and track financial transactions.
- **Double-Entry Ledger:** Maintain debit and credit entries for financial transactions.
- **Profile Management:** Manage user profile information.
- **OTP Verification:** OTP-based verification functionality.
- **Password Management:** Password-related account operations.
- **PDF Statements:** Generate downloadable account statements.
- **Admin Operations:** Administrative banking operations.
- **Settings:** Manage application and account settings.

## Technology Stack

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- PostgreSQL
- JWT Authentication
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript

### Development Tools
- IntelliJ IDEA
- Visual Studio Code
- PostgreSQL
- Postman
- Git and GitHub

## Project Structure

```text
Banking-Web-Application/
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
│   │   │   │
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   │
│   │   └── test/
│   │
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
├── bank forntend/
│   ├── index.html
│   ├── style.css
│   └── script.js
│
├── .gitignore
└── README.md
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

The application uses PostgreSQL as its relational database.

Before running the application:

1. Install PostgreSQL.
2. Create a database for the banking application.
3. Configure the database connection in the backend configuration using your local credentials.
4. Configure the required application environment variables.

Never commit real database passwords, JWT secrets, email credentials, or API keys to a public repository.

## Running the Application

### 1. Clone the Repository

```bash
git clone https://github.com/Tadivalasasiva/Banking-Web-Application.git
```

### 2. Navigate to the Backend

```bash
cd Banking-Web-Application/bank-backend
```

### 3. Configure the Database

Configure your PostgreSQL database connection and required environment variables.

### 4. Run the Spring Boot Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The Spring Boot application will start using the configured application port.

### 5. Run the Frontend

Open the `bank forntend` directory in Visual Studio Code and launch `index.html` using Live Server or another suitable local web server.

## API Testing

API endpoints can be tested using **Postman**.

Configure the backend base URL and provide the required authentication token for protected endpoints.

## Learning Outcomes

This project demonstrates practical implementation of:

- Java object-oriented programming.
- Spring Boot application development.
- REST API development.
- Spring Security and JWT authentication.
- PostgreSQL database integration.
- Spring Data JPA and Hibernate.
- Layered backend architecture.
- Financial transaction processing.
- Git and GitHub version control.

## Disclaimer

This project is developed for educational and learning purposes. It is not intended for real-world banking operations or production financial transactions.

## Author

**Tadivalasa Siva**

GitHub: [Tadivalasasiva](https://github.com/Tadivalasasiva)

## Repository

[Banking Web Application – GitHub](https://github.com/Tadivalasasiva/Banking-Web-Application)