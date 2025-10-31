# 🎉 Event Planner Application

A full-stack web app that allows **Admins** to create/manage events and **Users** to RSVP (Going / Maybe / Decline).  
Implements **secure authentication** and **Role-Based Access Control (RBAC)** using Spring Security.

---

## 🧩 Technologies Used

| Layer | Technology | Why Chosen |
|-------|-------------|-------------|
| **Backend** | Java (JDK 21), Spring Boot 3.x | Stable, enterprise-grade REST API with built-in security |
| **Database** | MySQL + Spring Data JPA | Strong relational schema and integrity for events/RSVPs |
| **Frontend** | HTML, CSS, JavaScript (AJAX) | Lightweight and fast, ideal for simple responsive UI |
| **Security** | Spring Security + BCrypt | Ensures authentication, authorization, and password hashing |

---

## ⚙️ Setup & Run Instructions

### Prerequisites
- JDK 17+  
- Apache Maven  
- MySQL Server (running locally)

### Steps
1. **Create Database**
   ```sql
   CREATE DATABASE event_planner_db;
2. Update Configuration
   
In src/main/resources/application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/event_planner_db
spring.datasource.username=springuser
spring.datasource.password=springpass

3. Run Application
   
Open EventPlannerBackendApplication.java

Click Run or execute mvn spring-boot:run
4. Access UI

  Open: http://localhost:8080/index.html

 ---
 ### ER Diagram (Entity Relationship)

The schema uses a simple relational structure:

erDiagram
    USER ||--o{ RSVP : has
    EVENT ||--o{ RSVP : has
    
    USER {
        bigint user_id PK
        varchar username UK
        varchar password Hashed
        varchar role "ADMIN/USER"
    }

    EVENT {
        bigint event_id PK
        varchar title
        text description
        date date
        time start_time
        varchar location
    }
    
    RSVP {
        bigint rsvp_id PK
        bigint user_id FK "User response"
        bigint event_id FK "Event response"
        varchar status "Going/Maybe/Decline"
        UNIQUE (user_id, event_id)
    }
---
##🌐 API Endpoints

| Method          | Route                            | Role       | Purpose                                 |
| --------------- | -------------------------------- | ---------- | --------------------------------------- |
| POST            | `/api/auth/signup`               | Public     | Register new user (first becomes Admin) |
| GET             | `/api/user/events`               | USER/ADMIN | View upcoming events                    |
| POST            | `/api/user/rsvps/{id}?status=`   | USER/ADMIN | Add or update RSVP                      |
| GET             | `/api/user/rsvps/my`             | USER/ADMIN | View my RSVPs                           |
| POST/PUT/DELETE | `/api/admin/events/{id}`         | ADMIN      | Create, update, delete events           |
| GET             | `/api/admin/events/{id}/summary` | ADMIN      | View RSVP summary for event             |


---
👩‍💻 Author

Developed by: Apoorva Verma 
Stack: Java • Spring Boot • MySQL • HTML • CSS • JS



