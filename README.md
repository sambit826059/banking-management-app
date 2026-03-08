# Banking Management System

A backend banking system built with Java, Spring Boot, and MySQL that manages user accounts, transactions, and balance tracking.

## Features

- **Account Management**
  - Create new bank accounts
  - Retrieve account details by ID or account number
  - View all accounts
  - Check account balance

- **Transaction Management**
  - Deposit money into accounts
  - Withdraw money from accounts (with balance validation)
  - View transaction history for an account
  - View all transactions

- **Data Safety**
  - Transaction-safe operations using Spring's `@Transactional`
  - Data validation using Jakarta Bean Validation
  - Proper exception handling
  - Database consistency ensured through JPA

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher

## Setup Instructions

### 1. Database Setup

Create a MySQL database:

```sql
CREATE DATABASE banking_db;
```

Or the application will create it automatically if you have the appropriate permissions (see `application.properties`).

### 2. Configure Database Connection

Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Account Endpoints

#### Create Account
```
POST /api/accounts
Content-Type: application/json

{
  "accountNumber": "ACC001",
  "accountHolderName": "John Doe",
  "initialBalance": 1000.00
}
```

#### Get Account by ID
```
GET /api/accounts/{id}
```

#### Get Account by Account Number
```
GET /api/accounts/number/{accountNumber}
```

#### Get All Accounts
```
GET /api/accounts
```

#### Get Account Balance
```
GET /api/accounts/{id}/balance
```

### Transaction Endpoints

#### Deposit Money
```
POST /api/transactions/accounts/{accountId}/deposit
Content-Type: application/json

{
  "amount": 500.00,
  "description": "Salary deposit"
}
```

#### Withdraw Money
```
POST /api/transactions/accounts/{accountId}/withdraw
Content-Type: application/json

{
  "amount": 200.00,
  "description": "ATM withdrawal"
}
```

#### Get Transaction History
```
GET /api/transactions/accounts/{accountId}/history
```

#### Get All Transactions
```
GET /api/transactions
```

## Example Usage

### 1. Create an Account
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC001",
    "accountHolderName": "John Doe",
    "initialBalance": 1000.00
  }'
```

### 2. Make a Deposit
```bash
curl -X POST http://localhost:8080/api/transactions/accounts/1/deposit \
  -H "Content-Type: application/json" \
  -d '{
    "amount": 500.00,
    "description": "Salary deposit"
  }'
```

### 3. Make a Withdrawal
```bash
curl -X POST http://localhost:8080/api/transactions/accounts/1/withdraw \
  -H "Content-Type: application/json" \
  -d '{
    "amount": 200.00,
    "description": "ATM withdrawal"
  }'
```

### 4. Check Balance
```bash
curl http://localhost:8080/api/accounts/1/balance
```

### 5. View Transaction History
```bash
curl http://localhost:8080/api/transactions/accounts/1/history
```

## Project Structure

```
src/
├── main/
│   ├── java/com/banking/
│   │   ├── BankingApplication.java
│   │   ├── controller/
│   │   │   ├── AccountController.java
│   │   │   └── TransactionController.java
│   │   ├── dto/
│   │   │   ├── AccountRequest.java
│   │   │   └── TransactionRequest.java
│   │   ├── entity/
│   │   │   ├── Account.java
│   │   │   └── Transaction.java
│   │   ├── exception/
│   │   │   ├── AccountNotFoundException.java
│   │   │   ├── InsufficientBalanceException.java
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── repository/
│   │   │   ├── AccountRepository.java
│   │   │   └── TransactionRepository.java
│   │   └── service/
│   │       ├── AccountService.java
│   │       └── TransactionService.java
│   └── resources/
│       └── application.properties
└── pom.xml
```

## Technologies Used

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **MySQL**
- **Maven**
- **Jakarta Bean Validation**

## Notes

- All monetary operations use `BigDecimal` for precise decimal calculations
- Database transactions ensure data consistency
- Withdrawal operations validate sufficient balance before processing
- Account numbers must be unique
- All endpoints include proper error handling and validation

