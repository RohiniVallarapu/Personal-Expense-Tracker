# Personal Expense Tracker

A Java-based console application designed to help users
manage daily expenses, monitor spending habits and
maintain monthly budgets.

## Features

- Add and delete expenses
- View all recorded expenses
- Calculate total expenditure
- Filter expenses by category
- Set a monthly budget
- Track remaining monthly balance
- Detect budget overruns
- Validate user inputs

## Technologies Used

- Java
- Java Collections Framework
- BigDecimal
- Java Date and Time API
- Git and GitHub

## Project Structure

| File | Responsibility |
|------|----------------|
| Expense.java | Represents individual expenses |
| ExpenseManager.java | Handles business logic |
| Main.java | Handles user interaction |

## Concepts Implemented

- Object-Oriented Programming
- Encapsulation
- Constructor Initialization
- Method Overriding
- Exception Handling
- ArrayList Operations
- Financial Calculations

## How to Run

Install JDK 8 or later and clone the repository.

```bash
git clone https://github.com/RohiniVallarapu/Personal-Expense-Tracker.git
cd Personal-Expense-Tracker/src
javac -encoding UTF-8 Expense.java ExpenseManager.java Main.java
java Main
```

## Current Limitations

Expenses and budgets are stored in memory and are
cleared when the application exits.

## Future Enhancements

- MySQL database integration
- JDBC connectivity
- Web-based user interface
- Spring Boot REST APIs
- Expense analytics and visualization

## Author

Rohini Vallarapu