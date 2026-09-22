
# Employee CRUD Application

A simple Employee Management REST API built using **Spring Boot, MongoDB, and Spring MVC**. This application allows users to create, view, update, and delete employee records through REST APIs. It also includes a simple HTML landing page for adding employees.

## 🚀 Features

- Create a new employee
- Display all employees
- Find an employee by Employee ID
- Update employee details
- Delete an employee
- Store employee data in MongoDB
- Simple HTML landing page
- REST API integration

## 🛠️ Technologies Used

- **Java 17**
- **Spring Boot**
- **Spring MVC**
- **Spring Data MongoDB**
- **MongoDB**
- **HTML**
- **CSS**
- **JavaScript**
- **Maven**
- **Postman / Swagger** (API testing)

## 📂 Project Structure

```text
src
└── main
    ├── java
    │   └── com.example.employeecrud
    │       ├── controller
    │       ├── model
    │       ├── repository
    │       └── service
    └── resources
        └── static
            └── index.html
```

## 🔗 REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/employees` | Create a new employee |
| GET | `/employees/displayAll` | Display all employees |
| GET | `/employees/display/{employeeId}` | Find an employee by ID |
| PUT | `/employees/update/{employeeId}` | Update employee details |
| DELETE | `/employees/delete/{employeeId}` | Delete an employee |

## 📋 Employee Fields

Each employee record contains the following details:

- `employeeId`
- `employeeName`
- `employeeEmail`
- `location`

## ⚙️ Setup and Installation

### 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Open the Project

Open the project in an IDE such as **IntelliJ IDEA** or **Eclipse**.

### 3. Configure MongoDB

Make sure MongoDB is installed and running on your system.

Configure your MongoDB connection in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/employee_db
```

### 4. Run the Application

Run the main Spring Boot application class:

```text
EmployeecrudApplication.java
```

The application will start at:

```text
http://localhost:8080
```

## 🌐 Landing Page

Open the following URL in your browser:

```text
http://localhost:8080/index.html
```

The landing page provides a form for creating employee records.

## 🧪 API Testing

The REST APIs can be tested using:

- Postman
- Swagger UI

Example Swagger URL:

```text
http://localhost:8080/swagger-ui/index.html
```

## 📸 Screenshots

Screenshots of the application and API testing are included in the `screenshots` folder.

## 🎯 Project Objective

The objective of this project is to implement an Employee Management CRUD application using Spring Boot, REST APIs, and MongoDB while following a layered architecture consisting of controllers, services, repositories, and models.

## 👩‍💻 Author

**Rupsa Mondal**
