# Assignment 3 - Part A: Software Design Specification
## EduTech Learning Management System (Group 5)
**Module implemented:** Course Management Module (Java - Spring Boot microservice)

### 1. Introduction
This report is Assignment 3 Part A for the EduTech LMS. It continues from Assignment 2 and focuses on the Course Management Module as the selected complex module to implement in Java. The module provides course creation, listing, update, and deletion capabilities via a REST API and is designed as a microservice. The module serves as a core building block for course authoring and enrolment functions.

### 2. Design Goals
- Satisfy functional requirements: course creation & authoring (FR-03) and enrolment primitives (FR-04).
- Keep implementation minimal and demonstrable within time constraints.
- Ensure the code is maintainable, testable, and adheres to SOLID principles.
- Use an in-memory repository for demonstration; production would use a persistent DB.

### 3. Conceptual Class Diagram (textual + PlantUML)
```
@startuml
class Course {
  - id : String
  - title : String
  - description : String
  - instructorId : String
  - durationWeeks : int
  + getId()
  + setTitle()
}
class CourseRepository {
  - store : Map<String,Course>
  + save(Course)
  + findById(String)
  + findAll()
  + deleteById(String)
}
class CourseService {
  - repo : CourseRepository
  + create(Course)
  + getById(String)
  + getAll()
  + update(String, Course)
  + delete(String)
}
class CourseController {
  + create(Course)
  + list()
  + get(id)
  + update(id, Course)
  + delete(id)
}
CourseController --> CourseService
CourseService --> CourseRepository
CourseRepository --> Course
@enduml
```


### 4. Architectural Pattern
- Chosen architecture: **Microservices** at system level; **MVC (layered)** within the service.


### 5. Module Responsibilities and API
- **CourseController:** REST endpoints (CRUD)
- **CourseService:** Business logic and validation
- **CourseRepository:** Data storage (in-memory map)
- **Course (model):** Domain object

**API endpoints**
- POST `/api/courses` - create
- GET `/api/courses` - list
- GET `/api/courses/{id}` - fetch
- PUT `/api/courses/{id}` - update
- DELETE `/api/courses/{id}` - delete

### 6. Non-functional considerations
- **Scalability:** stateless REST service; can be replicated behind a load balancer.
- **Performance:** in-memory repository for demo; production to use a DB + caching.
- **Security:** endpoints should be protected with authentication and RBAC in production (not implemented here for demo).
- **Reliability:** data is ephemeral in this demo. Persistence and backups are required for production.

### 7. Testing & Verification
- Manual testing with Postman or curl: create, list, fetch, update, delete.
- Example curl:
  ```
  curl -X POST -H "Content-Type: application/json" -d '{"title":"ML","description":"Intro","instructorId":"76869","durationWeeks":8}' http://localhost:8080/api/courses
  ```

### 8. Deployment & Run Instructions
See README.md in the project root. Steps:
- JDK 17 and Maven installed
- `mvn clean package`
- `java -jar target/course-management-module-0.1.0.jar`


### Role-based authentication (implemented)
A simple HTTP Basic Authentication mechanism has been added for the demo. In-memory users `student`, `instructor`, and `admin` are created with roles STUDENT, INSTRUCTOR, and ADMIN. The service enforces role-based access: GET endpoints require any role, while POST/PUT/DELETE require INSTRUCTOR or ADMIN.
