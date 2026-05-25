# ⚡ TaskFlow — Smart Task Management System

> A production-grade full-stack task management application built with **Spring Boot + JWT Security + REST APIs** and a sleek animated frontend.

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green) ![JWT](https://img.shields.io/badge/JWT-Auth-blue) ![H2](https://img.shields.io/badge/Database-H2%2FMySQL-yellow)

---

## 🏗️ Tech Stack

### Backend
- **Java 17** + **Spring Boot 3.2**
- **Spring Security** with **JWT Authentication**
- **Spring Data JPA** (Hibernate ORM)
- **H2 In-Memory Database** (dev) / **MySQL** (production)
- **Bean Validation**, **BCrypt Password Encoding**
- **REST API** with full CRUD operations

### Frontend
- **Pure HTML5 / CSS3 / Vanilla JavaScript**
- Animated Kanban Board, Dashboard, Projects
- JWT-based auth flow
- Real-time search
- No dependencies — zero build step

---

## 🚀 Features

| Feature | Details |
|---|---|
| 🔐 Auth | Register / Login with JWT tokens |
| 📋 Tasks | Create, Read, Update, Delete tasks |
| 🗂️ Kanban | Drag-and-drop style board (TODO → IN_PROGRESS → IN_REVIEW → DONE) |
| 📁 Projects | Organize tasks under projects |
| 💬 Comments | Add comments to tasks |
| 🔍 Search | Full-text search across tasks |
| 📊 Dashboard | Live stats (total tasks, in progress, done, projects) |
| 👥 Users | Multi-user support with role-based access (ADMIN/USER) |

---

## 🛠️ Setup & Run

### Prerequisites
- Java 17+
- Maven 3.8+
- (Optional) MySQL for production

### 1. Clone the Repository
```bash
git clone https://github.com/YOUR_USERNAME/taskflow.git
cd taskflow
```

### 2. Run the Backend
```bash
cd backend
mvn spring-boot:run
```
Backend starts on: **http://localhost:8080**

H2 Console (dev): **http://localhost:8080/h2-console**

### 3. Open the Frontend
Open `frontend/index.html` directly in your browser, or serve it:
```bash
cd frontend
npx serve .
# or
python3 -m http.server 3000
```

### 4. Demo Login Credentials
| Username | Password | Role |
|---|---|---|
| `admin` | `admin123` | Admin |
| `ravi` | `ravi123` | User |
| `priya` | `priya123` | User |

---

## 📡 API Endpoints

### Authentication
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT token |

### Tasks
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks` | Create task |
| PUT | `/api/tasks/{id}` | Update task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete task |
| GET | `/api/tasks/search?keyword=x` | Search tasks |
| GET | `/api/tasks/stats/dashboard` | Dashboard statistics |
| POST | `/api/tasks/{id}/comments` | Add comment |
| GET | `/api/tasks/{id}/comments` | Get task comments |

### Projects
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/projects` | Get all projects |
| POST | `/api/projects` | Create project |
| DELETE | `/api/projects/{id}` | Delete project |

---

## 🗄️ Database Schema

```
Users ──< Tasks >── Projects
           |
        Comments
```

- **Users**: id, username, email, password (BCrypt), fullName, role, createdAt
- **Tasks**: id, title, description, priority, status, dueDate, assignedTo (FK), project (FK)
- **Projects**: id, name, description, color, owner (FK)
- **Comments**: id, content, task (FK), author (FK), createdAt

---

## 🔧 Switch to MySQL (Production)

In `application.properties`, comment out H2 section and uncomment MySQL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskflow
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
```

---

## 📁 Project Structure

```
taskflow/
├── backend/
│   ├── pom.xml
│   └── src/main/java/com/taskflow/
│       ├── TaskFlowApplication.java
│       ├── config/
│       │   ├── SecurityConfig.java
│       │   ├── JwtUtil.java
│       │   ├── JwtRequestFilter.java
│       │   └── DataInitializer.java
│       ├── model/
│       │   ├── User.java
│       │   ├── Task.java
│       │   ├── Project.java
│       │   └── Comment.java
│       ├── repository/
│       │   ├── UserRepository.java
│       │   ├── TaskRepository.java
│       │   ├── ProjectRepository.java
│       │   └── CommentRepository.java
│       ├── service/
│       │   ├── AuthService.java
│       │   ├── TaskService.java
│       │   └── CustomUserDetailsService.java
│       └── controller/
│           ├── AuthController.java
│           ├── TaskController.java
│           └── ProjectController.java
└── frontend/
    └── index.html
```

---

## 🎯 Key Concepts Demonstrated

- ✅ **Spring Boot** auto-configuration and REST API design
- ✅ **Spring Security** filter chain with JWT stateless auth
- ✅ **JPA Relationships** — @OneToMany, @ManyToOne, cascade operations
- ✅ **Custom JPQL queries** with @Query annotation
- ✅ **BCrypt password encoding**
- ✅ **Bean Validation** (@NotBlank, @Email)
- ✅ **CORS configuration** for cross-origin requests
- ✅ **Service layer** separation of concerns
- ✅ **Repository pattern** with Spring Data JPA

---

## 👨‍💻 Built For

This project was built to demonstrate advanced Java + Spring Boot skills for the **AutoRABIT Software Engineering Intern** position at GIET University Campus Drive, 2026.

---

*Made with ❤️ using Java, Spring Boot, and passion for clean code.*
