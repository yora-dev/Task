# Task API

A Spring Boot REST API for managing tasks and categories with JWT-based authentication and MySQL persistence.

## Features

- User signup/login with JWT access tokens
- Refresh token flow via HTTP-only cookie
- Task CRUD with status and priority
- Category CRUD with delete options (with or without tasks)
- User-scoped data access and auth via Spring Security

## Tech Stack

- Java 17
- Spring Boot (Web MVC, Security, Data JPA, Validation)
- MySQL
- JWT (jjwt)
- Lombok

## Requirements

- JDK 17
- MySQL (or compatible) database

## Configuration

The app expects the following environment variables (see `src/main/resources/application.yaml`):

- `DATABASE_URL` - JDBC URL, e.g. `jdbc:mysql://localhost:3306/task_db`
- `DATABASE_USERNAME`
- `DATABASE_PASSWORD`
- `JWT_SECRET` - HMAC secret string used to sign tokens

JWT expirations are configured in `src/main/resources/application.yaml`:

- `spring.jwt.accessTokenExpiration`
- `spring.jwt.refreshTokenExpiration`

## Running Locally

1. Export the required environment variables.
2. Start the app with Maven wrapper.

```bash
./mvnw spring-boot:run
```

To build a jar:

```bash
./mvnw clean package
```

## Authentication

- Login returns an access token in the response body.
- A refresh token is set as an HTTP-only cookie (`refreshToken`) scoped to `/auth/refresh`.
- Authenticated endpoints expect `Authorization: Bearer <access-token>`.

## API Overview

All responses use the wrapper:

```json
{
  "success": true,
  "errors": null,
  "data": { }
}
```

### Auth

- `POST /auth/signup` - Create a user
  - Body (JSON):

```json
{
  "username": "jane",
  "email": "jane@example.com",
  "password": "secret123"
}
```

- `POST /auth/login` - Authenticate and receive access token + refresh cookie
  - Body (JSON):

```json
{
  "username": "jane",
  "password": "secret123"
}
```

- `POST /auth/refresh` - Exchange refresh cookie for a new access token
  - Cookie: `refreshToken` (HTTP-only)

### Users

- `GET /users/me` - Get the currently authenticated user
  - Header: `Authorization: Bearer <access-token>`

### Categories

- `POST /category` - Create category
  - Header: `Authorization: Bearer <access-token>`
  - Body (JSON):

```json
{
  "name": "Work",
  "userId": 1
}
```

- `GET /category` - List user categories
  - Header: `Authorization: Bearer <access-token>`
- `GET /category/{categoryId}` - Get category by id
  - Header: `Authorization: Bearer <access-token>`
  - Path: `categoryId` (number)
- `PATCH /category/update/{categoryId}` - Update category
  - Header: `Authorization: Bearer <access-token>`
  - Path: `categoryId` (number)
  - Body (JSON):

```json
{
  "name": "Personal"
}
```

- `DELETE /category/deleteWithTasks/{categoryId}` - Delete category and tasks
  - Header: `Authorization: Bearer <access-token>`
  - Path: `categoryId` (number)
- `DELETE /category/deleteWithOutTasks/{categoryId}` - Delete category only
  - Header: `Authorization: Bearer <access-token>`
  - Path: `categoryId` (number)

### Tasks

- `POST /tasks` - Create task
  - Header: `Authorization: Bearer <access-token>`
  - Body (JSON):

```json
{
  "title": "Finish report",
  "description": "Send by end of day",
  "priority": "HIGH",
  "dueDate": "2026-02-23T12:00:00",
  "userId": 1,
  "categoryName": "Work"
}
```

- `GET /tasks?categoryId=...` - List tasks by category
  - Header: `Authorization: Bearer <access-token>`
  - Query: `categoryId` (number, required)
- `GET /tasks/user?userId=...` - List tasks by user
  - Header: `Authorization: Bearer <access-token>`
  - Query: `userId` (number, required)
- `GET /tasks/{taskId}` - Get task by id
  - Header: `Authorization: Bearer <access-token>`
  - Path: `taskId` (number)
- `PATCH /tasks/update/{taskId}` - Update task
  - Header: `Authorization: Bearer <access-token>`
  - Path: `taskId` (number)
  - Body (JSON):

```json
{
  "title": "Updated Task Title",
  "description": "Updated Task Description",
  "priority": "MEDIUM",
  "status": "IN_PROGRESS",
  "dueDate": "2026-02-23T15:30:00"
}
```

- `DELETE /tasks/{taskId}` - Delete task
  - Header: `Authorization: Bearer <access-token>`
  - Path: `taskId` (number)

## Data Model

- **User**: `username`, `email`, `password`, `createdAt`
- **Category**: `name`, `createdAt`, `updatedAt`, `user`, `tasks`
- **Task**: `title`, `description`, `status`, `priority`, `dueDate`, `createdAt`, `updatedAt`, `category`, `user`

Enums:

- `TaskStatus`: `TODO`, `IN_PROGRESS`, `DONE`
- `TaskPriority`: `LOW`, `MEDIUM`, `HIGH`

## Notes

- The API is stateless and uses JWT for authentication.
- Database schema is managed by Hibernate with `ddl-auto: update`.
