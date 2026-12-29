CREATE DATABASE IF NOT EXISTS expense_tracker;

USE expense_tracker;

CREATE TABLE IF NOT EXISTS expenses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    description VARCHAR(255),
    expense_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CHECK (amount > 0)
);

CREATE TABLE IF NOT EXISTS monthly_budgets (
    budget_year INT NOT NULL,
    budget_month INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,

    PRIMARY KEY (budget_year, budget_month),

    CHECK (budget_month BETWEEN 1 AND 12),
    CHECK (amount > 0)
);