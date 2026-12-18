# JobTracker – Job Application Tracking System

A Full Stack Java web application that helps users organize, track, and manage their job applications in one place.

## Features

- User registration and login
- JWT-based authentication and authorization
- Secure password hashing using BCrypt
- Add, edit, view, and delete job applications
- Track application status: Applied, Interview, Selected, and Rejected
- Search applications by company name
- Filter applications by status
- Dashboard with application statistics
- Charts for application status and monthly activity
- Follow-up date tracking and reminders
- Automated email reminders for pending follow-ups
- User-specific application data

## Technologies Used

**Backend**
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven
- JWT Authentication

**Frontend**
- HTML
- CSS
- JavaScript
- Chart.js

**Database**
- PostgreSQL

**Tools**
- Eclipse IDE
- pgAdmin
- Git and GitHub

## Project Structure

```text
jobtracker/
├── src/
│   ├── main/
│   │   ├── java/com/jobtracker/jobtracker/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── static/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Database Configuration

Create a PostgreSQL database named:

```sql
CREATE DATABASE job_tracker;
```

Configure the following environment variables before running the application:

| Variable | Description |
|---|---|
| DB_USERNAME | PostgreSQL username |
| DB_PASSWORD | PostgreSQL password |
| JWT_SECRET | Secret key used for JWT signing |
| MAIL_USERNAME | Gmail account used to send reminders |
| MAIL_PASSWORD | Gmail App Password |

Never commit actual passwords, JWT secrets, or email credentials to GitHub.

## Running the Application

1. Clone the repository:

```bash
git clone https://github.com/Naquibzilanikhan/JobTracker.git
```

2. Open the project in Eclipse as an existing Maven project.

3. Create the PostgreSQL database.

4. Configure the required environment variables.

5. Allow Maven to download the project dependencies.

6. Run `JobtrackerApplication.java` as a Spring Boot application.

7. Open the application in your browser:

```text
http://localhost:8090/
```

## Future Enhancements

- Deploy the application to a cloud platform
- Add automated backend tests
- Improve responsive mobile design
- Add advanced analytics and reporting
- Add password reset functionality

## Author

Naquibzilanikhan

GitHub: https://github.com/Naquibzilanikhan



Built using Java, Spring Boot, PostgreSQL, and modern web technologies.
## Application Screenshots

### Dashboard
![JobTracker Dashboard](screenshots/dashboard.webp)

### Login Page
![Login Page](screenshots/login.webp)

### Registration Page
![Registration Page](screenshots/register.webp)