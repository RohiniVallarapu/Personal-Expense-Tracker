# Personal Expense Tracker

A Java-based expense management application that helps users
record expenses, monitor spending, manage monthly budgets,
and track remaining balances using persistent MySQL storage.

## Features

- Add, view and delete expenses
- Filter expenses by category
- Calculate total expenditure
- Set and update monthly budgets
- Track remaining monthly balances
- Detect budget overruns
- Persistent database storage
- Input validation and exception handling

## Technology Stack

| Technology | Purpose |
|------------|---------|
| Java | Application development |
| MySQL | Database management |
| JDBC | Database connectivity |
| MySQL Connector/J | JDBC driver |
| Git and GitHub | Version control |

## Project Structure

| File | Responsibility |
|------|----------------|
| Expense.java | Expense data model |
| ExpenseManager.java | Business logic and SQL operations |
| DatabaseConnection.java | Database connectivity |
| Main.java | Console interface |
| database/schema.sql | Database schema |

## Database Design

### Expenses

Stores individual expense records including category,
amount, description and transaction timestamp.

### Monthly Budgets

Stores monthly spending limits using a composite
primary key consisting of year and month.

## Prerequisites

- JDK 25 (development version)
- MySQL Server
- MySQL Connector/J

## Installation and Setup

### 1. Clone the repository

```bash
git clone https://github.com/RohiniVallarapu/Personal-Expense-Tracker.git
cd Personal-Expense-Tracker
```

### 2. Configure the database

Execute the database/schema.sql script in MySQL Workbench.

### 3. Configure JDBC

Download MySQL Connector/J and place its JAR file
inside the lib directory.

The application expects MySQL on localhost:3306
with the username root by default.

Enter the database password when prompted at runtime.
Do not store passwords in the source code.

### 4. Compile the application

```powershell
javac -encoding UTF-8 -cp "lib/*" -d freshbin src/*.java
```

### 5. Run the application

```powershell
java -cp "freshbin;lib/*" Main
```

## Concepts Implemented

- Object-Oriented Programming
- Encapsulation and Constructor Overloading
- JDBC and Prepared Statements
- SQL Aggregate Functions
- Subqueries and Composite Primary Keys
- Exception Handling
- BigDecimal Arithmetic
- Java Date and Time API
- Try-with-resources

## Current Limitations

- Console-based user interface
- Single-user application
- No expense editing functionality

## Future Enhancements

- Responsive web interface
- Spring Boot REST APIs
- Interactive expense analytics
- User authentication
- Data export functionality

## Author

Rohini Vallarapu

[GitHub Profile](https://github.com/RohiniVallarapu)