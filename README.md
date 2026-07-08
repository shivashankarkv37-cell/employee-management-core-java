# Employee Management System (Core Java)

## 📌 Project Overview

This is a simple **Employee Management System** developed using **Core Java**. The project stores employee details in an `ArrayList` and allows users to search for an employee by name. It also demonstrates custom exception handling to validate user input.

## 🚀 Features

* Add employee records using constructors.
* Store employees in an `ArrayList`.
* Display all employee details.
* Search employees by name.
* Validate employee names using a custom exception.
* Override the `toString()` method for readable output.
* Handle exceptions using `try-catch-finally`.

## 🛠 Technologies Used

* Java
* IntelliJ IDEA
* Collections (`ArrayList`)
* Exception Handling
* Object-Oriented Programming (OOP)

## 📂 Project Structure

```
EmployeeManagement/
│
├── Employee.java
├── EmployeeManagement.java
└── InvalidEmployeeNameException.java
```

## 🧠 Concepts Covered

* Classes and Objects
* Constructors
* Encapsulation (Getters & Setters)
* Method Overriding (`toString()`)
* Collections (`ArrayList`)
* Exception Handling
* Custom Exceptions
* User Input using `Scanner`

## ▶️ How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Compile and run `EmployeeManagement.java`.
4. Enter an employee name when prompted.

## 💻 Sample Output

```
Enter the employee name:
shivu

Employee{id=1, age=20, name='shivu', salary=20000}
```

If the employee does not exist:

```
Enter the employee name:
john

employee not found
```

If an invalid name is entered:

```
Enter the employee name:
shivu123

Employee name must contain only letters.
```

## 🎯 Future Improvements

* Add new employees dynamically.
* Update employee details.
* Delete employee records.
* Search by ID.
* Sort employees by salary or age.
* Store employee data in a database using JDBC.
* Build a menu-driven application.
* Convert the project into a Spring Boot REST API.

## 👨‍💻 Author

Shivashankar KV
