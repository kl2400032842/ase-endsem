# Student Assignment Tracker — Java 25 WAR

Spring Boot REST API with MySQL. This project is configured for **Java 25** and **WAR packaging**.

## Requirements

- JDK 25
- Apache Maven 3.9+
- Docker Desktop (optional, for containerized run)

Verify versions:

```bash
java -version
mvn -version
```

## Build the WAR

```bash
mvn clean package
```

Generated artifact:

```text
target/student-assignment-tracker.war
```

The WAR is executable because the Spring Boot Maven plugin repackages it. Run it with:

```bash
java -jar target/student-assignment-tracker.war
```

Configure MySQL first. The default local connection is `jdbc:mysql://localhost:3306/assignment_db`, username `root`, password `root123`. Override with `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD`.

## Deploy to external Tomcat

The WAR is also configured for servlet-container deployment through `SpringBootServletInitializer`. Use a Jakarta-compatible Tomcat 10.1+ installation. Copy:

```text
target/student-assignment-tracker.war
```

to the Tomcat `webapps/` directory. Ensure Tomcat can reach the MySQL database and set the datasource environment variables for the Tomcat process.

## Run with Docker Compose

Docker builds the WAR using a Java 25 Maven image, then runs the executable WAR on Java 25:

```bash
docker compose up --build -d
docker compose logs -f app
```

API base URL: `http://localhost:8080/api/assignments`

Stop:

```bash
docker compose down
```

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/assignments` | Create an assignment |
| GET | `/api/assignments` | List all assignments |
| GET | `/api/assignments/{id}` | Get one assignment |
| PUT | `/api/assignments/{id}` | Update assignment details |
| PUT | `/api/assignments/{id}/complete` | Mark assignment completed |
| DELETE | `/api/assignments/{id}` | Delete an assignment |

Example create request:

```json
{
  "title": "Java Assignment",
  "subject": "Programming",
  "dueDate": "2026-12-01"
}
```

## Git feature branch workflow

```bash
git init
git add .
git commit -m "Initial project setup"
git branch -M main
git checkout -b feature/mark-assignment-completed
# Implement/test the completion feature
git add .
git commit -m "Implement mark assignment as completed"
git checkout main
git merge feature/mark-assignment-completed
```

## User stories

1. As a student, I want to add assignments with a title, subject, and due date.
2. As a student, I want to view all assignments.
3. As a student, I want to update assignment details.
4. As a student, I want to mark assignments as completed.
5. As a student, I want to delete assignments that are no longer required.

Note: Database credentials in the sample configuration are for coursework/local testing only. Use secure secrets for real deployments.
