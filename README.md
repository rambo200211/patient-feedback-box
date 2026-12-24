# Patient Feedback Box

A full-stack web application developed for Kelaniya Care Hospital
as part of Full-Stack Software Development Lab Sheet 13.

## Technologies Used

- React
- TypeScript
- Spring Boot
- MongoDB
- Docker
- Docker Compose
- Nginx
- JUnit 5
- Mockito
- Selenium

## Features

- Submit patient feedback
- Display recent feedback
- Validate patient name and message
- Store feedback in MongoDB
- Automated unit and end-to-end testing
- Docker-based deployment

## Project Structure

- backend - Spring Boot REST API
- frontend - React and TypeScript application
- e2e-tests - Selenium automated tests
- docker-compose.yml - Docker Compose configuration

## Run the Application

Make sure Docker Desktop is running.

```bash
docker compose up --build -d
```

Frontend: http://localhost:3000

Backend API: http://localhost:8081/api/feedback

## Run Backend Tests

```bash
cd backend
mvn test
```

## Run Selenium Tests

Keep the Docker containers running.

```bash
cd e2e-tests
mvn test
```

## Stop the Application

```bash
docker compose down
```

## Author

Name: U.K.R.Bhagya

Student ID: PS/2022/229

University of Kelaniya

Course: Full-Stack Software Development

Lab Sheet: 13
