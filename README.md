# RestJobApp

A full-stack job portal application built with Spring Boot (backend) and React (frontend).

## Features

- **Backend (Spring Boot)**:
  - RESTful API for job postings
  - AOP for logging, performance tracking, and validation
  - In-memory repository for job data

- **Frontend (React)**:
  - Job listing and search functionality
  - Add new job postings
  - Responsive UI with Tailwind CSS

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Node.js 16+
- npm or yarn

## Installation and Setup

### Backend

1. Navigate to the `backend` directory:
   ```
   cd backend
   ```

2. Build and run the application:
   ```
   ./mvnw spring-boot:run
   ```

   The backend will start on `http://localhost:8080`.

### Frontend

1. Navigate to the `frontend/job-portal-ui` directory:
   ```
   cd frontend/job-portal-ui
   ```

2. Install dependencies:
   ```
   npm install
   ```

3. Start the development server:
   ```
   npm run dev
   ```

   The frontend will start on `http://localhost:5173` (default Vite port).

## API Endpoints

- `GET /jobs` - Retrieve all job postings
- `GET /jobs/{id}` - Retrieve a specific job posting
- `POST /jobs` - Add a new job posting
- `PUT /jobs/{id}` - Update a job posting
- `DELETE /jobs/{id}` - Delete a job posting

## Project Structure

```
RestJobApp/
├── backend/          # Spring Boot application
│   ├── src/
│   │   ├── main/java/com/rest/jobapp/
│   │   │   ├── controller/    # REST controllers
│   │   │   ├── model/         # Data models
│   │   │   ├── repository/    # Data repositories
│   │   │   ├── service/       # Business logic
│   │   │   └── aop/           # Aspect-oriented programming
│   │   └── resources/         # Application properties
│   └── pom.xml
└── frontend/         # React application
    └── job-portal-ui/
        ├── src/
        │   ├── components/    # React components
        │   ├── pages/         # Application pages
        │   └── services/      # API services
        └── package.json
```

## Technologies Used

- **Backend**: Spring Boot, Maven, Java
- **Frontend**: React, Vite, Tailwind CSS, Axios

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## License

This project is licensed under the MIT License.