# Employee Salary Record Management System

A Java-based web application designed to manage employee information and salary records through a centralized and user-friendly interface. The application uses JSP and Servlets for web functionality, JDBC for database connectivity, and MySQL for persistent data storage.

## Project Overview

The Employee Salary Record Management System simplifies employee and salary record management by providing dedicated modules for authentication, employee management, and salary management.

The application follows a structured Java web architecture in which JSP handles the presentation layer, Servlets process user requests, JDBC connects to the database, and MySQL stores application records.

## Features

- **User Login:** Login interface for accessing the application.
- **Dashboard:** Displays the main navigation and employee summary.
- **Employee Management:** Access employee records and add employee details.
- **Salary Management:** Access salary records and add salary details.
- **Database Connectivity:** Uses JDBC to communicate with MySQL.
- **User Navigation:** Provides navigation between dashboard, employee and salary modules.
- **Logout:** Allows users to end their application session.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| JSP | Dynamic web pages |
| Servlets | Request handling and application control |
| JDBC | Database connectivity |
| MySQL | Database management |
| HTML | Web page structure |
| CSS | Styling and responsive design |
| Apache Tomcat 9 | Web application server |
| Eclipse IDE | Development environment |

## System Architecture

The application follows a layered web architecture:

```text
             USER / BROWSER
                    |
                    v
                JSP PAGES
                    |
                    v
              JAVA SERVLETS
                    |
                    v
             DAO / JDBC LAYER
                    |
                    v
               MYSQL DATABASE
                    |
                    v
             RESPONSE TO USER
```

### Architecture Explanation

1. **Presentation Layer:** JSP pages display forms, dashboards and employee or salary records.
2. **Controller Layer:** Servlets receive HTTP requests and control application workflows.
3. **Database Access Layer:** JDBC handles SQL operations between Java and MySQL.
4. **Database Layer:** MySQL stores employee and salary information.

## Application Modules

### 1. Login Module
- Provides the employee login interface.
- Accepts email and password.
- Sends login details to the server for authentication.

### 2. Dashboard Module
- Displays the main application dashboard.
- Provides navigation to employee and salary sections.
- Displays the total employee count.

### 3. Employee Management Module
- Provides access to the employee list.
- Supports adding employee information.
- Displays employee records.

### 4. Salary Management Module
- Provides access to salary records.
- Supports adding salary information.
- Displays salary details.

## Project Structure

The project follows a typical Java web application structure. The exact package and file names may vary depending on your Eclipse project.

```text
Employee-Salary-Record-Management-System/
│
├── src/
│   └── main/
│       └── java/
│           └── com/demo/
│               ├── controller/
│               ├── dao/
│               ├── model/
│               └── util/
│
├── WebContent/
│   ├── css/
│   │   └── style.css
│   │
│   ├── WEB-INF/
│   │   └── web.xml
│   │
│   ├── dashboard.jsp
│   ├── login.jsp
│   └── register.jsp
│
└── README.md
```

## Database Configuration

1. Install and start MySQL Server.
2. Create the project database.
3. Create the required employee and salary tables.
4. Configure the database connection in your Java database utility or DAO class.

Example JDBC connection:

```java
String url = "jdbc:mysql://localhost:3306/your_database";
String username = "root";
String password = "your_password";

Connection con = DriverManager.getConnection(
    url, username, password
);
```

Replace the database name and credentials with your actual configuration.

## Installation and Setup

### Prerequisites

- JDK 21 or compatible Java version
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9
- MySQL Server
- MySQL JDBC Driver

### Steps to Run

1. Clone or download the project.
2. Open Eclipse IDE.
3. Select **File → Import → Existing Projects into Workspace**.
4. Select the project folder.
5. Configure the JDK and Apache Tomcat 9 server.
6. Configure the MySQL database connection.
7. Ensure the MySQL JDBC driver is available in the project.
8. Clean and build the project.
9. Run the application on Apache Tomcat.
10. Open the application in your browser.

Example local URL:

```text
http://localhost:9059/Salary_record_-Management_System/
```

Make sure the context path and port match your Eclipse/Tomcat configuration.

## Future Enhancements

- Generate downloadable monthly salary slips.
- Add role-based access control.
- Generate employee and salary reports.
- Add salary history and audit tracking.
- Improve form validation and error handling.
- Add advanced search and filtering.

## Learning Outcomes

Through this project, I gained practical experience in:

- Java web application development.
- JSP and Servlet integration.
- JDBC and MySQL database connectivity.
- MVC and layered application concepts.
- HTTP request and response handling.
- Web application deployment using Apache Tomcat.
- Frontend development using HTML and CSS.

## Author

**Sri Sai Manikantha**

Java Full Stack Developer | B.Tech Computer Science and Engineering

## License

This project is developed for educational and learning purposes.