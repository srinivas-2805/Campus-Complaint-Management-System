
<div align="center">

# 🏫 Campus Complaint Management System

### A Full-Stack Platform for Smarter Campus Complaint Resolution

A centralized platform that enables students to raise complaints, track their progress, and helps administrators manage and resolve campus issues efficiently.

<p>
  <a href="https://campus-complaint-management-system-mauve.vercel.app/">
    <img src="https://img.shields.io/badge/Live_Demo-Visit_Application-2563EB?style=for-the-badge" />
  </a>
  <a href="https://github.com/srinivas-2805/Campus-Complaint-Management-System">
    <img src="https://img.shields.io/badge/GitHub-Source_Code-181717?style=for-the-badge&logo=github" />
  </a>
</p>

</div>

---

## 📌 About the Project

The **Campus Complaint Management System (CCMS)** is a full-stack web application designed to simplify and streamline complaint handling within educational institutions.

Traditional complaint-handling processes can be slow and difficult to track. CCMS provides a centralized platform where students can submit complaints and monitor their status, while administrators can manage complaints and coordinate their resolution.

The application aims to improve transparency, accountability, and communication between students and administrators.

## ✨ Key Features

- **User Authentication:** Secure registration and login.
- **Complaint Submission:** Students can raise complaints with relevant details.
- **Complaint Tracking:** Track complaint status and progress.
- **Complaint Management:** Administrators can review and manage submitted complaints.
- **Status Updates:** Keep complaint records updated throughout the resolution process.
- **Centralized Dashboard:** Manage complaint-related information through a web interface.
- **Responsive Interface:** Access the application across different screen sizes.

## 🛠️ Technology Stack

| Category | Technologies |
|---|---|
| Frontend | React.js, JavaScript, HTML5, CSS3 |
| Backend | Java, Spring Boot |
| Database | MongoDB |
| API Communication | REST APIs |
| Build Tool | Maven |
| Version Control | Git, GitHub |
| Frontend Deployment | Vercel |
| Backend Deployment | Render |

## 🏗️ Application Architecture

The application follows a frontend-backend architecture.

```text
          Student / Administrator
                    |
                    v
             React Frontend
                    |
               REST APIs
                    |
                    v
             Spring Boot API
                    |
                    v
                MongoDB
```

- **Frontend:** Handles the user interface and user interactions.
- **Backend:** Processes requests, implements application logic, and exposes REST APIs.
- **Database:** Stores application and complaint-related information.

## 📂 Project Structure

```text
Campus-Complaint-Management-System/
│
├── client/
│   └── React Frontend
│
├── ccms-backend-springboot/
│   └── ccms-backend/
│       └── Spring Boot Backend
│
├── .gitignore
└── README.md
```

## 🚀 Live Application

Experience the deployed application:

**Frontend:** https://campus-complaint-management-system-mauve.vercel.app/

**Backend:** https://campus-complaint-backend-poyn.onrender.com/

## ⚙️ Local Setup

### Prerequisites

Make sure you have installed:

- Java 17 or compatible project-required JDK
- Maven
- Node.js and npm
- MongoDB
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/srinivas-2805/Campus-Complaint-Management-System.git

cd Campus-Complaint-Management-System
```

### 2. Start the Backend

```bash
cd ccms-backend-springboot/ccms-backend

./mvnw spring-boot:run
```

Configure your database connection and other required environment variables before starting the backend.

### 3. Start the Frontend

Open another terminal:

```bash
cd Campus-Complaint-Management-System/client

npm install

npm run dev
```

Open the local URL printed by Vite in your browser.

## 🔐 Configuration

Configure the required application properties and environment variables for:

- Database connection
- Backend server port
- Authentication and security settings
- Frontend API base URL
- Any additional integrations used by the application

Never commit passwords, secret keys, database credentials, or private environment files to GitHub.

## 🎯 Project Goals

- Digitize campus complaint management.
- Improve complaint tracking and visibility.
- Reduce manual complaint-handling overhead.
- Provide a structured complaint resolution workflow.
- Build practical experience with full-stack application development.

## 🔮 Future Enhancements

- Real-time complaint status notifications.
- Advanced complaint analytics and reporting.
- Complaint prioritization and categorization.
- Improved administrative dashboards.
- Automated email notifications.

## 👨‍💻 Author

**Srinivasa Rao**

B.Tech Computer Science and Engineering | RGUKT Basar

- GitHub: https://github.com/srinivas-2805
- Portfolio: https://zapfolio.in/srinivas_28_04-ob

---

<p align="center">
  <i>Building practical solutions through technology. 🚀</i>
</p>
