# Employee Salary Record Management System

A Java web application to manage employee details and monthly salary records. It has two roles: **Admin** (manages employees and salaries) and **Employee** (views own profile and own salary). Built with JSP, Servlets, JDBC and MySQL, and deployed on Apache Tomcat 9.

---

## Table of Contents

1. [Features](#1-features)
2. [Technology Stack](#2-technology-stack)
3. [System Architecture](#3-system-architecture)
4. [Project Structure](#4-project-structure)
5. [Package and Folder Description](#5-package-and-folder-description)
6. [Application Modules](#6-application-modules)
7. [URL Mapping](#7-url-mapping)
8. [Application Flow](#8-application-flow)
9. [Database Design](#9-database-design)
10. [Validation Rules](#10-validation-rules)
11. [Security](#11-security)
12. [Screenshots](#12-screenshots)
13. [Installation and Setup](#13-installation-and-setup)
14. [How to Use](#14-how-to-use)
15. [Future Enhancements](#15-future-enhancements)
16. [Learning Outcomes](#16-learning-outcomes)
17. [Author](#17-author)
18. [License](#18-license)

---

## 1. Features

**Admin**
- Login and logout with session management
- Dashboard showing the total number of employees
- Add, edit, view and delete employees
- Add salary records and delete salary records
- View salary records of all employees

**Employee**
- Register a new account
- Login and view own profile
- View own monthly salary records

**General**
- Automatic net salary calculation
- Duplicate email and duplicate monthly salary prevention
- Role-based access control using a servlet filter
- Clear error messages through custom exceptions

---

## 2. Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| JSP + JSTL | Dynamic web pages |
| Servlets | Request handling and control |
| JDBC | Database connectivity |
| MySQL | Database |
| HTML, CSS | Page structure and styling |
| Apache Tomcat 9 | Web server |
| Eclipse IDE | Development environment |

---

## 3. System Architecture

The application uses a layered (MVC style) architecture.

```text
 Browser
    |
    v
 JSP Pages  <------------------+
    |                          |
    v                          |
 Filter (login + role check)   |
    |                          |
    v                          |
 Servlet (Controller)  --------+  (forward to JSP)
    |
    v
 Service (validation + business logic)
    |
    v
 DAO (SQL using JDBC)
    |
    v
 MySQL Database
```

| Layer | Responsibility |
|---|---|
| Presentation | JSP pages show forms, lists and dashboard |
| Filter | Checks login and role before the request reaches a servlet |
| Controller | Servlets receive requests and select the view |
| Service | Validates input and applies business rules |
| DAO | Executes SQL queries |
| Database | Stores employee and salary data |

---

## 4. Project Structure

```text
Salary record -Management System/
│
├── src/main/java/com/demo/
│   ├── bootstrap/
│   │   └── AdminBootstrap.java
│   ├── controller/
│   │   ├── EmployeeServlet.java
│   │   ├── LoginServlet.java
│   │   ├── LogoutServlet.java
│   │   ├── RegisterServlet.java
│   │   └── SalaryServlet.java
│   ├── dao/
│   │   ├── EmployeeDao.java
│   │   ├── EmployeeDaoImpl.java
│   │   ├── SalaryDao.java
│   │   └── SalaryDaoImpl.java
│   ├── exception/
│   │   ├── DuplicateEmailException.java
│   │   ├── DuplicateSalaryException.java
│   │   ├── EmployeeException.java
│   │   ├── EmployeeNotFoundException.java
│   │   └── InvalidCredentialException.java
│   ├── filter/
│   │   └── AuthenticationFilter.java
│   ├── model/
│   │   ├── Employee.java
│   │   └── Salary.java
│   ├── Service/
│   │   ├── EmployeeService.java
│   │   ├── EmployeeServiceImpl.java
│   │   ├── SalaryService.java
│   │   └── SalaryServiceImpl.java
│   └── util/
│       └── DBConnection.java
│
├── src/main/webapp/
│   ├── css/
│   │   └── style.css
│   ├── WEB-INF/
│   │   ├── lib/
│   │   │   ├── jstl-1.2.jar
│   │   │   └── mysql-connector-j-9.7.0.jar
│   │   ├── views/
│   │   │   ├── dashboard.jsp
│   │   │   ├── employee-form.jsp
│   │   │   ├── employee-list.jsp
│   │   │   ├── error.jsp
│   │   │   ├── my-salary.jsp
│   │   │   ├── profile.jsp
│   │   │   ├── salary-form.jsp
│   │   │   └── salary-list.jsp
│   │   └── web.xml
│   ├── index.jsp
│   ├── login.jsp
│   └── register.jsp
│
└── README.md
```

---

## 5. Package and Folder Description

### Java packages (`com.demo`)

| Package | Description |
|---|---|
| `model` | Data classes `Employee` and `Salary` with getters and setters |
| `util` | `DBConnection` creates the JDBC connection to MySQL |
| `dao` | Data Access Objects. Interfaces plus implementations that run SQL with `PreparedStatement` |
| `Service` | Business logic and validation. Calculates net salary |
| `exception` | Custom exceptions for clear user messages |
| `filter` | `AuthenticationFilter` protects `/employees/*` and `/salaries/*` |
| `controller` | Servlets that handle requests and forward to JSP pages |
| `bootstrap` | `AdminBootstrap` creates the first Admin account (run once) |

### Web folders

| Folder / File | Description |
|---|---|
| `login.jsp`, `register.jsp` | Public pages |
| `index.jsp` | Redirects to the login page |
| `WEB-INF/views` | Protected pages. Reachable only through a servlet |
| `WEB-INF/lib` | MySQL connector and JSTL jar files |
| `WEB-INF/web.xml` | Deployment descriptor |
| `css/style.css` | Styling for all pages |

---

## 6. Application Modules

### 6.1 Authentication Module
- `LoginServlet` verifies email and password and creates a session (id, name, email, role). Session timeout is 20 minutes.
- `RegisterServlet` creates a new account with the role `EMPLOYEE`.
- `LogoutServlet` invalidates the session.

### 6.2 Dashboard Module
- Shows a welcome message and the total employee count.
- Quick links to add an employee and add a salary.

### 6.3 Employee Management Module (Admin)
- List all employees
- Add a new employee
- Edit employee name, email and contact
- Delete an employee

### 6.4 Salary Management Module
- Admin: view all salaries, add a salary, delete a salary
- Employee: view own salary records

### 6.5 Profile Module (Employee)
- Shows the logged-in employee's ID, name, email and contact.
- Link to "My Salary Records".

---

## 7. URL Mapping

| URL | Method | Access | Description |
|---|---|---|---|
| `/login.jsp` | GET | Public | Login page |
| `/login` | POST | Public | Authenticate user |
| `/register.jsp` | GET | Public | Registration page |
| `/register` | POST | Public | Create employee account |
| `/logout` | POST | Logged in | End session |
| `/employees/dashboard` | GET | Admin | Dashboard |
| `/employees/list` | GET | Admin | All employees |
| `/employees/new` | GET | Admin | Add employee form |
| `/employees/edit?id=` | GET | Admin | Edit employee form |
| `/employees/create` | POST | Admin | Save new employee |
| `/employees/update` | POST | Admin | Update employee |
| `/employees/delete` | POST | Admin | Delete employee |
| `/employees/profile` | GET | Logged in | Own profile |
| `/salaries/my` | GET | Logged in | Own salary records |
| `/salaries/list` | GET | Admin | All salary records |
| `/salaries/new` | GET | Admin | Add salary form |
| `/salaries/create` | POST | Admin | Save salary |
| `/salaries/delete` | POST | Admin | Delete salary |

---

## 8. Application Flow

### 8.1 General request flow

```text
Browser -> Filter -> Servlet -> Service -> DAO -> MySQL
                                                    |
Browser <- JSP <- Servlet <-------------------------+
```

### 8.2 Login flow

1. User enters email and password on `login.jsp`.
2. `LoginServlet` calls `EmployeeServiceImpl.login()`.
3. The service checks the input, and the DAO reads the user by email.
4. On success a session is created.
5. Admin is redirected to `/employees/dashboard`, and Employee to `/employees/profile`.
6. On failure the user returns to the login page with an error message.

### 8.3 Add salary flow

1. Admin opens `/salaries/new`. The servlet loads employees and shows `salary-form.jsp`.
2. Admin submits the form to `/salaries/create`.
3. The filter confirms the user is an Admin.
4. `SalaryServiceImpl` validates data and calculates the net salary.
5. `SalaryDaoImpl` inserts the record into MySQL.
6. The user is redirected to `/salaries/list`.

### 8.4 Forward and redirect

| | Forward | Redirect |
|---|---|---|
| Used for | Showing a page with data | After login, logout, save or delete |
| Browser URL | Does not change | Changes |
| Request data | Kept | Lost |

---

## 9. Database Design

**Database name:** `salary_db`

### Tables

**employees**

| Column | Type | Notes |
|---|---|---|
| id | INT | Primary key, auto increment |
| fullname | VARCHAR(50) | Not null |
| email | VARCHAR(50) | Unique, not null |
| password | VARCHAR(100) | Not null |
| contact | VARCHAR(15) | |
| role | VARCHAR(20) | `ADMIN` or `EMPLOYEE` |

**salaries**

| Column | Type | Notes |
|---|---|---|
| id | INT | Primary key, auto increment |
| employee_id | INT | Foreign key to `employees.id` |
| salary_month | VARCHAR(7) | Format `YYYY-MM` |
| basic | DECIMAL(12,2) | |
| allowances | DECIMAL(12,2) | |
| deductions | DECIMAL(12,2) | |
| net_salary | DECIMAL(12,2) | Basic + Allowances - Deductions |

A unique key on (`employee_id`, `salary_month`) prevents two salary records for the same month.

### SQL script

```sql
CREATE DATABASE IF NOT EXISTS salary_db;
USE salary_db;

CREATE TABLE employees (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    fullname  VARCHAR(50)  NOT NULL,
    email     VARCHAR(50)  NOT NULL UNIQUE,
    password  VARCHAR(100) NOT NULL,
    contact   VARCHAR(15),
    role      VARCHAR(20)  NOT NULL DEFAULT 'EMPLOYEE'
);

CREATE TABLE salaries (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    employee_id   INT           NOT NULL,
    salary_month  VARCHAR(7)    NOT NULL,
    basic         DECIMAL(12,2) NOT NULL,
    allowances    DECIMAL(12,2) NOT NULL DEFAULT 0,
    deductions    DECIMAL(12,2) NOT NULL DEFAULT 0,
    net_salary    DECIMAL(12,2) NOT NULL,
    CONSTRAINT fk_salary_employee FOREIGN KEY (employee_id)
        REFERENCES employees(id) ON DELETE CASCADE,
    CONSTRAINT uq_employee_month UNIQUE (employee_id, salary_month)
);
```

---

## 10. Validation Rules

| Field | Rule |
|---|---|
| Full name | At least 3 characters |
| Email | Valid email format, must be unique |
| Password | At least 8 characters |
| Contact | 10 digits, starting with 6 to 9 |
| Salary month | Format `YYYY-MM` |
| Basic salary | Greater than 0 |
| Allowances, Deductions | 0 or more |
| Net salary | Deductions cannot exceed earnings |
| Salary record | Only one record per employee per month |

---

## 11. Security

- **Authentication filter** blocks users who are not logged in.
- **Role check** allows only Admin to create, update or delete records.
- **Session** is recreated at login and expires after 20 minutes of inactivity.
- **PreparedStatement** is used for all queries to prevent SQL injection.
- **WEB-INF/views** keeps JSP pages hidden from direct browser access.
- **`<c:out>`** is used to escape user data in JSP pages.

---

## 12. Screenshots

Place your screenshots in a `screenshots/` folder and update the file names below.

| Page | Preview |
|---|---|
| Login | ![Login](screenshots/login.png) |
| Admin Dashboard | ![Dashboard](screenshots/dashboard.png) |
| Employee List | ![Employees](screenshots/employees.png) |
| Add Employee | ![Add Employee](screenshots/add-employee.png) |
| Salary Records | ![Salaries](screenshots/salaries.png) |
| Add Salary | ![Add Salary](screenshots/add-salary.png) |

---

## 13. Installation and Setup

### Prerequisites
- JDK 11 or higher (developed with JDK 23)
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9
- MySQL Server and MySQL Workbench

### Steps

1. Clone or download the project.
2. Open MySQL Workbench and run the SQL script from [Database Design](#9-database-design).
3. Open `src/main/java/com/demo/util/DBConnection.java` and set your MySQL URL, username and password.
4. In Eclipse, go to **File > Import > Existing Projects into Workspace** and select the project folder.
5. Configure the JDK and Apache Tomcat 9 in Eclipse.
6. Confirm both jars are present in `WEB-INF/lib` (MySQL connector and JSTL).
7. Create the first Admin: edit the email and password in `AdminBootstrap.java`, then right-click it and choose **Run As > Java Application** (run once).
8. Clean and build the project.
9. Right-click the project and choose **Run As > Run on Server**.
10. Open the application in your browser:

```text
http://localhost:<port>/<context-path>/
```

Use the port and context path shown in your Eclipse and Tomcat configuration.

---

## 14. How to Use

**As Admin**
1. Log in with the admin account.
2. Use the dashboard to open Employees or Salaries.
3. Add employees, then add monthly salaries for them.

**As Employee**
1. Register on the registration page, or ask the Admin to add you.
2. Log in to see your profile.
3. Click "My Salary Records" to view your salary history.

---

## 15. Future Enhancements

- Password hashing (for example BCrypt)
- Downloadable monthly salary slips (PDF)
- Employee and salary reports
- Search and filter options
- Salary history and audit tracking
- Edit option for salary records
- Move database credentials to a configuration file

---

## 16. Learning Outcomes

- Java web application development with JSP and Servlets
- JDBC and MySQL connectivity
- Layered architecture: Controller, Service and DAO
- Session handling, filters and role-based access
- Custom exception handling and input validation
- Deployment on Apache Tomcat

---

## 17. Author

**Sri Sai Manikantha**
Java Full Stack Developer | B.Tech Computer Science and Engineering

---

## 18. License

This project is developed for educational and learning purposes.
