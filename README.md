# 🚀 TaskFlow - Task Management System

TaskFlow is a web-based task management application built using **Spring Boot**, **Thymeleaf**, and **PostgreSQL**. It helps users organize their daily tasks by providing an intuitive interface to create, update, track, search, and manage tasks efficiently.

The project was developed to gain hands-on experience with full-stack Java development, database integration, and cloud deployment.

---

## 🌐 Live Demo

**Application:** https://minproject-crud-operations-2.onrender.com/

---

## 📸 Screenshots

> Add screenshots of the following pages here.

- Dashboard
- Task List
- Add Task
- Edit Task
- Search Tasks

---

## ✨ Features

- Dashboard with task statistics
- Create new tasks
- Update existing tasks
- Delete tasks
- Mark tasks as completed
- Search tasks by keyword
- Filter tasks by status
- Priority management (Low, Medium, High)
- Due date management
- Responsive Bootstrap UI
- PostgreSQL database integration
- Cloud deployment using Render

---

## 🛠️ Tech Stack

### Backend
- Java 21
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- Hibernate

### Frontend
- Thymeleaf
- HTML5
- CSS3
- Bootstrap 5

### Database
- PostgreSQL
- MySQL (Local Development)

### Deployment
- Docker
- Render
- GitHub

---

## 📂 Project Structure
```
<img width="1440" height="740" alt="image" src="https://github.com/user-attachments/assets/d320f2c2-24e4-4260-81ef-2b7b254a5bb8" />
```
```
src
├── main
│   ├── java
│   │   └── com.taskflow.todo
│   │       ├── controller
│   │       ├── entity
│   │       ├── repository
│   │       └── TodoApplication.java
│   │
│   └── resources
│       ├── static
│       ├── templates
│       └── application.properties
```

---

## 📊 Dashboard

The dashboard provides a quick overview of the application.

- Total Tasks
- Completed Tasks
- Pending Tasks
- High Priority Tasks

This allows users to monitor their productivity at a glance.

---

## 🔍 Task Management

Users can:

- Add new tasks
- Edit task details
- Delete tasks
- Mark tasks as completed
- Assign priorities
- Set due dates
- Search tasks
- Filter tasks based on completion status

---

## ⚙️ Getting Started

### Clone Repository

```bash
git clone https://github.com/Karthikjv27/MinProject_CRUD_operations.git
```

### Navigate

```bash
cd MinProject_CRUD_operations/todo
```

### Run

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

## 🗄️ Database Configuration

Update `application.properties`.

Example for MySQL

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todo_db
spring.datasource.username=root
spring.datasource.password=your_password
```

For cloud deployment, environment variables are used.

---

## 🚀 Deployment

The application is containerized using Docker and deployed on **Render**.

Environment variables:

```
DB_URL
DB_USERNAME
DB_PASSWORD
PORT
```

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience with:

- Spring Boot MVC architecture
- CRUD application development
- Spring Data JPA
- Hibernate ORM
- Thymeleaf template engine
- PostgreSQL integration
- Docker containerization
- Git & GitHub workflow
- Cloud deployment using Render

---

## 🔮 Future Enhancements

- User Authentication
- User Registration
- Email Notifications
- Task Categories
- Dark Mode
- REST API
- Mobile Responsive Improvements
- File Attachments
- Task Reminders

---

## 👨‍💻 Author

**Karthikeyan**

GitHub:
https://github.com/Karthikjv27

---

## 📄 License

This project is developed for learning purposes and may be freely used for educational and personal projects.
