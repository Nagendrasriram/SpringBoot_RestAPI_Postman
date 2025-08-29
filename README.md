

# 📝 Student Management System (Spring Boot Beginner Project)

A simple **Student Management System** built using **Spring Boot, Spring Data JPA, and REST APIs**.  
This project is designed for beginners to learn how to build and consume RESTful APIs with database integration.

---

## 🎯 Objectives
The application allows you to:
- ➕ Add a new student
- 📋 View all students
- 🔍 Get a student by ID
- ✏️ Update student details
- ❌ Delete a student

---

## 🛠️ Tech Stack
- **Backend:** Spring Boot 3, Spring Data JPA, Hibernate  
- **Database:** MySQL (or H2 for in-memory testing)  
- **Build Tool:** Maven  
- **Language:** Java 17+  

---

## 📂 Project Structure
```

StudentLearn/
├── src/main/java/com/example/studentlearn
│    ├── controller/    # REST Controllers
│    ├── model/         # Entity classes
│    ├── repository/    # JPA Repositories
│    └── service/       # Business logic
└── src/main/resources/
└── application.properties

````

---

## 🚀 Getting Started

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/your-username/student-management-system.git
cd student-management-system
````

### 2️⃣ Configure Database

In `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> 💡 Use `spring.jpa.hibernate.ddl-auto=create` for first run if you want tables to be created automatically.

### 3️⃣ Run the Application

```bash
mvn spring-boot:run
```

App will be running at:
👉 `http://localhost:8080`

---

## 📡 API Endpoints

| Method | Endpoint         | Description            |
| ------ | ---------------- | ---------------------- |
| POST   | `/students`      | Add a new student      |
| GET    | `/students`      | Get all students       |
| GET    | `/students/{id}` | Get student by ID      |
| PUT    | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete student by ID   |

---

## 🧪 Sample JSON (POST/PUT)

```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "age": 21
}
```



## 🌟 Future Enhancements

* ✅ Swagger API Documentation
* ✅ Validation for inputs (Spring Validation)
* ✅ Pagination & Sorting for students
* ✅ Deploy on Docker / Cloud

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repo
2. Create a new branch (`feature/your-feature`)
3. Commit your changes
4. Open a Pull Request

---

## 🧑‍💻 Author

**Nagendra Sriram**
🔗 [LinkedIn](https://www.linkedin.com/in/nagendrasriram103)
📌 [GitHub](https://github.com/Nagendrasriram)

---

⭐ Don’t forget to **star this repo** if you found it useful!


