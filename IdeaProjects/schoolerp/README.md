# School ERP

Spring Boot backend API for a School ERP website and mobile app.

## Included dependencies

- Spring Web
- Spring Security
- OAuth2 Client
- Spring Data JPA
- MySQL Driver
- Lombok
- Validation

## Run locally

1. Create or start MySQL.
2. Update `src/main/resources/application.yml` with your MySQL username and password.
3. Start the backend:

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

## Starter endpoints

- `GET /api/health`
- `GET /api/students`
- `POST /api/students`
- `GET /api/students/{id}`
- `PUT /api/students/{id}`
- `DELETE /api/students/{id}`

Student endpoints require login. Public endpoints are `/` and `/api/health`.

## OAuth2 login

Set these environment variables before running if you want Google login:

```bash
export GOOGLE_CLIENT_ID=your-client-id
export GOOGLE_CLIENT_SECRET=your-client-secret
```

Then open `http://localhost:8080/oauth2/authorization/google`.

## Suggested next modules

- Users, roles, and permissions
- Classes and sections
- Teachers and staff
- Attendance
- Fees and invoices
- Exams and marks
- Timetable
- Parent/student mobile API
