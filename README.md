
# E-commerce API Automation Testing

## Project Overview

This project is an API automation testing framework developed to validate the functionality of the DummyJSON e-commerce API.

The framework uses REST Assured and TestNG to automate API test scenarios, validate HTTP responses, and verify response data.

## Technologies Used

- Java 21
- Maven
- REST Assured 5.5.0
- TestNG 7.10.2
- Allure Report
- IntelliJ IDEA

## API Under Test

Base URL: https://dummyjson.com/

API documentation: https://dummyjson.com/docs

## Test Coverage

The framework covers the following scenarios:

### Product API Tests
- Retrieve all products
- Retrieve a single product
- Retrieve a non-existing product
- Retrieve a product using an invalid ID
- Create a new product
- Update a product using PUT
- Update a product using PATCH
- Delete a product
- Send a request to an invalid endpoint
- Create a product with an empty request body

### Authentication API Tests
- Login with valid credentials
- Login with an invalid password
- Login without a password
- Access user profile with a valid token
- Access user profile without a token

## Test Execution

Run all tests using Maven:

```bash
mvn clean test
```

## Allure Report

Generate the Allure report:

```bash
mvn io.qameta.allure:allure-maven:2.15.0:report
```

Serve the report:

```bash
mvn io.qameta.allure:allure-maven:2.15.0:serve
```

## Test Results

- Total automated test scenarios: 15
- Test framework: TestNG
- API automation: REST Assured
- Reporting: Allure

## Project Structure

```text

ecommerce-api-automation/
│
├── .allure/
├── .idea/
├── .mvn/
├── allure-results/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── automation/
│   │   │           └── Main.java
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│           └── api/
│               └── ProductApiTest.java
│
├── target/
├── .gitignore
├── pom.xml
└── README.md

```

## Important Note

DummyJSON is a mock REST API. POST, PUT, PATCH, and DELETE operations simulate data changes and do not persistently modify the actual database.

## Author

QA Automation Portfolio Project
