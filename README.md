# Course Management Module (EduTech LMS)

## Overview
This is a minimal Java Spring Boot microservice implementing the **Course Management** module for the EduTech LMS. 
It provides simple REST endpoints to create, retrieve, update and delete courses using an in-memory repository.

## Prerequisites
- Java JDK 17+
- Maven 3.8+

## Build and Run
1. Build:
   ```
   mvn clean package
   ```
2. Run:
   ```
   java -jar target/course-management-module-0.1.0.jar
   ```
   or during development:
   ```
   mvn spring-boot:run
   ```

## API Endpoints (default base `http://localhost:8080/api/courses`)
- POST `/api/courses` - create a new course (JSON body)
- GET `/api/courses` - list all courses
- GET `/api/courses/{id}` - get course by id
- PUT `/api/courses/{id}` - update course by id
- DELETE `/api/courses/{id}` - delete course by id

Example Course JSON:
```json
{
  "title": "Intro to Machine Learning",
  "description": "Basics of ML algorithms.",
  "instructorId": "65935",
  "durationWeeks": 8
}
```

## Notes
- This service uses an in-memory repository (ConcurrentHashMap). Data will be lost on restart.
- Intended for demo purposes for Assignment 3 Part A. See the accompanying report for design details.


## Authentication (Demo)
This demo uses **HTTP Basic Authentication** (in-memory users) for role-based access control.

Pre-created users (for demo):
- **admin** / **adminpass** — ROLE_ADMIN (can create/update/delete/list)
- **instructor** / **instructorpass** — ROLE_INSTRUCTOR (can create/update/delete/list)
- **student** / **studentpass** — ROLE_STUDENT (can only list and view)

> NOTE: This uses `NoOpPasswordEncoder` for simplicity (plain text passwords). **Do not use this in production.**

### Curl examples with Basic Auth
- Create course (instructor or admin):
```
curl -u instructor:instructorpass -X POST -H "Content-Type: application/json" -d '{"title":"Intro to ML","description":"Basics","instructorId":"65935","durationWeeks":8}' http://localhost:8080/api/courses
```
- List courses (any role):
```
curl -u student:studentpass http://localhost:8080/api/courses
```
- Get course:
```
curl -u student:studentpass http://localhost:8080/api/courses/{id}
```
- Update course (instructor or admin):
```
curl -u instructor:instructorpass -X PUT -H "Content-Type: application/json" -d '{"title":"ML Updated","description":"Updated","instructorId":"65935","durationWeeks":10}' http://localhost:8080/api/courses/{id}
```
- Delete course (instructor or admin):
```
curl -u admin:adminpass -X DELETE http://localhost:8080/api/courses/{id}
```
