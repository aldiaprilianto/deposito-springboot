# Business Deposit API

This is a Spring Boot application that provides CRUD operations for managing business deposits in a bank.

## Features

- Create, Read, Update, and Delete deposits
- Search deposits by account holder name, account number, or status
- RESTful API design
- MySQL database integration

## API Endpoints

### Create a Deposit
- **POST** `/api/deposits`
- Request body: DepositDTO

### Get All Deposits
- **GET** `/api/deposits`

### Get Deposit by ID
- **GET** `/api/deposits/{id}`

### Update Deposit
- **PUT** `/api/deposits/{id}`
- Request body: DepositDTO

### Delete Deposit
- **DELETE** `/api/deposits/{id}`

### Get Deposits by Account Holder Name
- **GET** `/api/deposits/account-holder/{name}`

### Get Deposits by Account Number
- **GET** `/api/deposits/account-number/{number}`

### Get Deposits by Status
- **GET** `/api/deposits/status/{status}`

## Database Configuration

The application is configured to connect to a MySQL database with the following settings:
- Host: localhost
- Port: 3306
- Database: deposito
- Username: root
- Password: 123

## Technologies Used

- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- Maven