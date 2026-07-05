# Banking Application (Bankapp)

A RESTful web service for managing bank accounts, built using **Spring Boot**, **Spring Data JPA**, and **MySQL**. 

This application exposes endpoints to perform standard banking operations such as creating accounts, retrieving details, depositing/withdrawing funds, and closing/deleting accounts.

---

## 🚀 Features

- **Account Management**: Create and delete bank accounts.
- **Transactions**: Securely deposit and withdraw funds.
- **Information Retrieval**: Get details for a single account or retrieve list of all accounts.

---

## 🛠️ Technology Stack

- **Java**: version 17
- **Framework**: Spring Boot
- **Database**: MySQL (relational database)
- **Data Access**: Spring Data JPA / Hibernate
- **Utility**: Project Lombok (automatic getters, setters, constructors)
- **Build Tool**: Maven

---

## 📁 Repository Structure

Below are the primary source files and directories of the application:

* **[pom.xml](file:///c:/Users/HP/Desktop/SPRING-BOOT-PROJECT/bankapp/pom.xml)**: Maven dependency management & plugins.
* **[application.properties](file:///c:/Users/HP/Desktop/SPRING-BOOT-PROJECT/bankapp/src/main/resources/application.properties)**: Server and MySQL database settings.
* **[Account.java](file:///c:/Users/HP/Desktop/SPRING-BOOT-PROJECT/bankapp/src/main/java/bankingapp/bankapp/entity/Account.java)**: JPA entity representing the `Account` table.
* **[AccountRepository.java](file:///c:/Users/HP/Desktop/SPRING-BOOT-PROJECT/bankapp/src/main/java/bankingapp/bankapp/repository/AccountRepository.java)**: Repository interface for database queries.
* **[AccountService.java](file:///c:/Users/HP/Desktop/SPRING-BOOT-PROJECT/bankapp/src/main/java/bankingapp/bankapp/service/AccountService.java)**: Business logic interface.
* **[AccountServiceImp.java](file:///c:/Users/HP/Desktop/SPRING-BOOT-PROJECT/bankapp/src/main/java/bankingapp/bankapp/service/AccountServiceImp.java)**: Implementation class for business logic.
* **[AccountController.java](file:///c:/Users/HP/Desktop/SPRING-BOOT-PROJECT/bankapp/src/main/java/bankingapp/bankapp/controller/AccountController.java)**: Exposes REST APIs at the `/account` base URL.

---

## 🌐 API Endpoints

All request/response payloads are in JSON format.

| HTTP Method | Endpoint | Description |
| :--- | :--- | :--- |
| **POST** | `/account/create` | Create a new bank account |
| **GET** | `/account/{accountNumber}` | Retrieve details of a specific account |
| **GET** | `/account/getallaccounts` | Retrieve details of all accounts |
| **PUT** | `/account/deposit/{accountNumber}/{amount}` | Deposit a specific amount into an account |
| **PUT** | `/account/withdraw/{accountNumber}/{amount}` | Withdraw a specific amount from an account |
| **DELETE** | `/account/delete/{accountNumber}` | Permanently close/delete an account |

### Sample JSON Payloads

#### 1. Create Account (`POST /account/create`)
**Request Body:**
```json
{
  "account_holder_name": "John Doe",
  "account_balance": 1500.00
}
```

**Response Body:**
```json
{
  "account_number": 1,
  "account_holder_name": "John Doe",
  "account_balance": 1500.00
}
```

#### 2. Get Account Details (`GET /account/1`)
**Response Body:**
```json
{
  "account_number": 1,
  "account_holder_name": "John Doe",
  "account_balance": 1500.00
}
```

---

## ⚙️ Setup and Installation

### Prerequisites
- **Java Development Kit (JDK 17)** installed and configured.
- **MySQL Server** running.
- **Maven** (optional, maven wrapper `./mvnw` is included in the project root).

### Step 1: Database Setup
Login to your MySQL terminal or database client, and create the database specified in properties:
```sql
CREATE DATABASE bankdb;
```

### Step 2: Configure Properties
Open `src/main/resources/application.properties` and update the database username and password config to match your local setup:
```properties
spring.datasource.url = jdbc:mysql://localhost:3306/bankdb
spring.datasource.username = <YOUR_MYSQL_USERNAME>
spring.datasource.password = <YOUR_MYSQL_PASSWORD>
```

### Step 3: Run the Application
Open a terminal in the project directory and execute:
```bash
# On Linux/macOS
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```
The application will start, and the table schema will be generated/updated automatically in MySQL.
