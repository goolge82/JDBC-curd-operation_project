# Student Management System | Java JDBC & MySQL

##  Project Overview

The **Student Management System** is a Java-based application developed using Core Java, JDBC, and MySQL.

This project demonstrates how Java applications interact with relational databases to perform CRUD (Create, Read, Update, Delete) operations.

It follows the **DAO (Data Access Object) Design Pattern** to separate database operations from application logic, making the code more organized, reusable, and maintainable.

##  Features

- **Create Student:** Insert student details into the MySQL database.
- **Read Students:** Retrieve and display all student records.
- **Get Student by ID:** Fetch individual student details using Student ID.
- **Update Student:** Modify existing student information.
- **Delete Student:** Remove student records using Student ID.
- **Database Connectivity:** Establish reusable database connections using JDBC.
- **SQL Injection Prevention:** Use PreparedStatement with parameterized queries.

##  Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| JDBC | Database connectivity |
| MySQL | Relational database |
| Eclipse IDE | Development environment |
| SQL | Database operations |

## Project Architecture

The project follows a layered architecture using Controller, Model, DAO, and Database components.

```text
          StudentController
                 |
                 v
             Student
              Model
                 |
                 v
          StudentDAO Interface
                 |
                 v
         StudentDAOImpl
                 |
                 v
          DBConnection
                 |
                 v
             MySQL
             Database
```

### Architecture Explanation

**1. Controller Layer**
- Handles application execution.
- Creates Student objects.
- Assigns student details using setter methods.
- Calls DAO methods to perform database operations.

**2. Model Layer**
- Contains the Student class.
- Stores student information such as ID, name, and marks.
- Uses getter and setter methods to access and modify data.

**3. DAO Layer**
- Contains the StudentDAO interface and StudentDAOImpl implementation.
- Handles database operations.
- Implements CRUD functionality using JDBC.

**4. Utility Layer**
- Contains the DBConnection class.
- Establishes a reusable connection between Java and MySQL.
- Avoids repeating database connection code.

**5. Database Layer**
- Uses MySQL to store and manage student records.

##  Database Configuration

### Step 1: Create Database

```sql
CREATE DATABASE b77;
```

### Step 2: Select Database

```sql
USE b77;
```

### Step 3: Create Student Table

```sql
CREATE TABLE student (
    sid INT PRIMARY KEY,
    sname VARCHAR(100),
    marks INT
);
```

### Step 4: Configure JDBC Connection

Update your `DBConnection.java` file with your MySQL credentials.

```java
Class.forName("com.mysql.cj.jdbc.Driver");

Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/b77",
    "YOUR_USERNAME",
    "YOUR_PASSWORD"
);
```

##  JDBC Concepts Implemented

- **DriverManager:** Establishes database connections.
- **Connection:** Manages the database connection.
- **PreparedStatement:** Executes parameterized SQL queries.
- **ResultSet:** Retrieves records from SELECT queries.
- **executeQuery():** Executes SELECT statements.
- **executeUpdate():** Executes INSERT, UPDATE, and DELETE statements.
- **Exception Handling:** Handles database-related exceptions.

## Main Project Components

| Class / Interface | Responsibility |
|---|---|
| StudentController | Controls application execution |
| Student | Stores student information |
| StudentDAO | Defines database operations |
| StudentDAOImpl | Implements DAO methods |
| DBConnection | Establishes MySQL connectivity |

## How to Run the Project

1. Clone this repository.

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project in Eclipse IDE.

3. Make sure Java and MySQL are installed.

4. Add the MySQL Connector/J dependency to your project.

5. Create the database and student table using the SQL commands above.

6. Configure your database username and password in `DBConnection.java`.

7. Run `StudentController.java`.

8. Execute the required CRUD operations and verify the results in MySQL.

## Learning Outcomes

Through this project, I gained practical experience in:

- Java Database Connectivity (JDBC).
- Implementing CRUD operations.
- Understanding the DAO Design Pattern.
- Connecting Java applications with MySQL.
- Using PreparedStatement to prevent SQL injection.
- Working with ResultSet and SQL queries.
- Organizing Java applications using layered architecture.

## Author

**Charan**

Java Developer | Learning Backend Development

---

If you find this project useful, feel free to star the repository!

**Built with Java, JDBC & MySQL.**
