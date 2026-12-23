# TaskFlow – Task Management System
🚀 Live Demo: https://taskflow-task-management-system-frontend.onrender.com

A full-stack task management application built using **Java, Spring Boot, React, and MySQL**. TaskFlow helps users organize their daily activities, manage priorities, track progress, and stay productive through a clean and responsive dashboard.

## 🚀 Features

### Authentication
- User registration and login.
- JWT-based authentication.
- Secure password encryption using BCrypt.
- Protected REST APIs.

### Task Management
- Create, view, update, and delete tasks.
- Set task priorities: LOW, MEDIUM, HIGH.
- Manage task statuses:
  - TODO
  - IN_PROGRESS
  - COMPLETED
- Assign due dates to tasks.
- Search and filter tasks.

### Dashboard
- Total tasks overview.
- To-do, in-progress, and completed statistics.
- High-priority and overdue task tracking.
- Tasks due today.
- Upcoming and recent tasks.
- Task distribution pie chart.
- Overall completion progress.
- Daily motivational quote using a third-party REST API.

### User Interface
- Modern and responsive dashboard.
- Sidebar navigation.
- Task creation and editing modal.
- Search and filtering.
- Loading and error handling.
- Responsive layouts for different screen sizes.

## 🛠️ Technology Stack

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT Authentication
- Hibernate
- Maven

### Frontend
- React
- Vite
- JavaScript
- HTML5
- CSS3
- Recharts
- Lucide React
- Fetch API

### Database
- MySQL
- TiDB Cloud

### Deployment
- Render – Backend
- Render / Vercel – Frontend
- GitHub – Source Code Management

## 📁 Project Structure

```text
TaskFlow/
│
├── taskflow-backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/taskflow/
│   │       │   ├── config/
│   │       │   ├── controller/
│   │       │   ├── dto/
│   │       │   ├── entity/
│   │       │   ├── exception/
│   │       │   ├── repository/
│   │       │   ├── security/
│   │       │   └── service/
│   │       └── resources/
│   │           └── application.properties
│   ├── pom.xml
│   └── Dockerfile
│
└── taskflow-frontend/
    ├── src/
    │   ├── components/
    │   ├── pages/
    │   ├── services/
    │   ├── styles/
    │   └── App.jsx
    ├── public/
    ├── package.json
    └── vite.config.js
```

## ⚙️ Installation and Setup

### Prerequisites

Make sure you have installed:

- Java 21 or later
- Node.js and npm
- Maven
- MySQL or TiDB Cloud
- Git

### 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd TaskFlow
```

### 2. Backend Setup

Navigate to the backend directory:

```bash
cd taskflow-backend
```

Configure your database and JWT environment variables.

Set the following environment variables:

| Variable | Description |
|---|---|
| DB_URL | MySQL JDBC connection URL |
| DB_USERNAME | Database username |
| DB_PASSWORD | Database password |
| JWT_SECRET | Base64-encoded JWT signing secret |

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Backend runs locally at:

`http://localhost:8086`

### 3. Frontend Setup

Open another terminal:

```bash
cd taskflow-frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Frontend runs locally at:

`http://localhost:5174`

## 🔗 REST API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate user |

### Tasks

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Get all user tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

**Note:** Task endpoints require a valid JWT access token in the Authorization header.

```text
Authorization: Bearer YOUR_JWT_TOKEN
```

## 🌐 Third-Party API Integration

TaskFlow integrates the Quotely public REST API to display a daily motivational quote on the dashboard.

- API: https://quotely.lol/api/v1/today
- No API key required.
- Daily quote caching using browser local storage.
- Displays quote, author, and category.

API documentation: https://quotely.lol/developers

## 🔒 Security

- JWT-based stateless authentication.
- BCrypt password hashing.
- Protected task management endpoints.
- User-specific task access.
- Database credentials managed through environment variables.
- CORS configuration for frontend-backend communication.

## 🚀 Live Deployment

- **Frontend:** [Add your deployed frontend URL]
- **Backend:** https://taskflow-task-management-system-e3zv.onrender.com

## 📸 Screenshots

Add screenshots of your application here:

- Dashboard
- Login Page
- Registration Page
- My Tasks Page
- Create Task Modal

## 🎯 Future Enhancements

- Task reminders and notifications.
- Task categories and labels.
- Advanced analytics.
- Calendar-based task visualization.
- Export task reports.
- Email notifications.

## 👨‍💻 Author

**Adarsh Kumar**

- GitHub: https://github.com/adarsh123-dev

## 📄 License

This project is developed for educational and portfolio purposes.
