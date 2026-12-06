# Bank Management System

A console-based Bank Management System developed using Core Java. This project demonstrates Object-Oriented Programming concepts through basic banking operations such as account creation, deposits, withdrawals, fund transfers, and account management.

## Features

- Create Savings Accounts
- Create Current Accounts
- Deposit money into an account
- Withdraw money from an account
- Transfer money between accounts
- Search for an account using its account number
- Display all account details
- Validate account information and prevent duplicate account numbers
- Handle invalid amounts and insufficient balance using exception handling

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList (Java Collections Framework)
- Exception Handling
- Custom Exceptions
- Scanner for user input

## OOP Concepts Implemented

- **Encapsulation:** Used private fields and getter methods to protect account and customer data.
- **Inheritance:** SavingsAccount and CurrentAccount inherit from the BankAccount class.
- **Abstraction:** BankAccount is an abstract class.
- **Polymorphism:** Method overriding and parent-class references are used to handle different account types.

## Project Structure

BankManagementSystem/
│
├── Customer.java
├── BankAccount.java
├── SavingAccount.java
├── CurrentAccount.java
├── Bank.java
├── InvalidAmountException.java
├── InsufficientBalanceException.java
└── Main.java
```

## How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/vandana-gariya/BankManagementSystem
   ```

2. Open the project in your preferred Java IDE.

3. Compile the Java files.

4. Run the `Main.java` file.

5. Follow the menu displayed in the console to perform banking operations.

## Learning Outcomes

Through this project, I practised:
- Applying OOP concepts in a practical application.
- Working with inheritance and abstract classes.
- Managing multiple objects using ArrayList.
- Implementing custom exception handling.
- Building an interactive console-based application.

## Future Improvements

- Integrate MySQL using JDBC for persistent data storage.
- Implement database transaction management.
- Add user authentication.
- Develop a REST API using Spring Boot.

---

**Note:** This is a learning project developed to practise Core Java and Object-Oriented Programming concepts.