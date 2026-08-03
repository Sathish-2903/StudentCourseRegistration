# Student Course Registration System

A console-based **Student–Course Registration** application built with **Java, Hibernate 6 (JPA), and MySQL**, following a clean layered architecture (`Main → Service → DAO → Hibernate → MySQL`).

This project demonstrates a real-world **Many-to-Many** relationship between `Student` and `Course` using `@ManyToMany`, `@JoinTable`, and `mappedBy`, along with proper session/transaction management, lazy loading, and layered validation.

---

## Features

### Student Management
- Add Student
- View Student by ID
- View All Students
- Update Student
- Delete Student

### Course Management
- Add Course
- View Course by ID
- View All Courses
- Update Course
- Delete Course

### Enrollment Management
- Enroll Student into Course
- View Student with Enrolled Courses
- View Course with Enrolled Students
- Remove Enrollment

---

## Tech Stack

| Layer          | Technology              |
|----------------|--------------------------|
| Language       | Java 17                 |
| Build Tool     | Maven                   |
| ORM            | Hibernate 6 (JPA / Jakarta Persistence) |
| Database       | MySQL                   |
| Architecture   | Layered (DAO → Service → App) |

No Spring Boot, no Lombok, no generic DAO — plain Hibernate with hand-written boilerplate to keep the ORM mechanics explicit.

---

## Project Structure

```
StudentCourseRegistration
│
├── src/main/java
│   ├── com.glenwood.app
│   │      Main.java                  # Console entry point / menu system
│   │
│   ├── com.glenwood.entity
│   │      Student.java                # @ManyToMany owning side
│   │      Course.java                 # @ManyToMany mappedBy side
│   │
│   ├── com.glenwood.dao
│   │      StudentDAO.java             # CRUD + enrollment persistence
│   │      CourseDAO.java              # CRUD persistence
│   │
│   ├── com.glenwood.service
│   │      StudentCourseService.java   # Business rules & validation
│   │
│   ├── com.glenwood.util
│   │      HibernateUtil.java          # SessionFactory singleton
│
├── src/main/resources
│      hibernate.cfg.xml               # DB connection & mapping config
│
└── pom.xml
```

---

## Entity Relationship

```
Student (Many) <-----------> Course (Many)
```

- `Student` is the **owning side** — holds `@JoinTable(name = "student_course", ...)`.
- `Course` is the **inverse side** — mapped with `mappedBy = "courses"`.
- Association is `FetchType.LAZY`; collections are only initialized when explicitly needed (e.g. "View Student Courses").
- `CascadeType.ALL` is applied on the relationship.

A join table `student_course` is auto-created to store the many-to-many links.

---

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8+

### 1. Create the database
```sql
CREATE DATABASE student_course_registration_db;
```
Hibernate will auto-create the tables (`hibernate.hbm2ddl.auto=update`) on first run.

### 2. Configure the connection
Edit `src/main/resources/hibernate.cfg.xml` with your MySQL credentials:
```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/student_course_registration_db?useSSL=false&amp;serverTimezone=UTC</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">your_password</property>
```

### 3. Build and run
```bash
mvn clean compile
mvn exec:java
```

Or build a runnable jar and execute manually:
```bash
mvn clean package
java -cp target/classes:$(find ~/.m2 -name '*.jar' | tr '\n' ':') com.glenwood.app.Main
```

---

## Sample Menu

```
==========================================
 STUDENT COURSE REGISTRATION SYSTEM
==========================================
1. Student Management
2. Course Management
3. Enrollment Management
4. Exit
==========================================
```

Each module opens its own sub-menu (Student / Course / Enrollment) with CRUD and enrollment operations, formatted table output, and clear success/error messages.

---

## Validation Rules

- Name fields cannot be empty
- Email must match a valid email format
- Phone number must be exactly 10 digits
- Course code must be unique
- Student email must be unique
- Enrollment must reference an existing Student and Course
- Duplicate enrollment is blocked
- Removing a non-existent enrollment is blocked

---

## Exception Handling

- All exceptions are caught and shown as clean, user-friendly messages — no stack traces are ever printed.
- Every write operation runs inside an explicit `Transaction`. On failure, the transaction is rolled back before the session is closed, and the DAO layer surfaces the real error (e.g. *"Student is already enrolled in this course."*) instead of a masked connection error.
- `SessionFactory` is closed cleanly on application exit via `HibernateUtil.shutdown()`.

---

## Key Test Scenarios Covered

| Scenario                        | Expected Behavior                              |
|----------------------------------|-------------------------------------------------|
| Enroll student twice in same course | "Student is already enrolled in this course." |
| Enroll with invalid student ID   | "Student with ID X does not exist."             |
| Enroll with invalid course ID    | "Course with ID X does not exist."               |
| Remove a non-existing enrollment | "No such enrollment exists for this student and course." |
| View Student Courses             | Lazily loaded courses fetched only on demand    |

---

## License

This project is built for academic/portfolio purposes.
