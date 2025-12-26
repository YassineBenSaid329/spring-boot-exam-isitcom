# 📚 Spring Boot Exam - Company & Employee Management API

A RESTful API built with Spring Boot for managing companies (Entreprise) and employees (Employe) with a bidirectional relationship.

## 🎓 Project Context

This project was developed as part of a university exam at **Institut Supérieur d'Informatique et des Techniques de Communication (ISI)** - University of Sousse.

**Course:** Web Development and Multimedia Applications  
**Level:** 3LM  
**Date:** January 10, 2025  
**Duration:** 1h30

## 📋 Features

- **Entity Management:**
  - Entreprise (Company) with unique business name
  - Employe (Employee) with quality and seniority tracking
  - Bidirectional OneToMany/ManyToOne relationship

- **REST API Endpoints:**
  - `POST /employes/add` - Add a new employee
  - `GET /employes/recherche1?intitule=X&qualite=Y` - Search employees by company name and quality
  - `GET /employes/recherche2/{year}` - Search employees with seniority less than specified years

- **Advanced Features:**
  - Spring Data JPA derived queries
  - Service layer architecture
  - JSON serialization with circular reference prevention
  - MySQL database integration

## 🛠️ Technologies Used

- **Java 17**
- **Spring Boot 4.0.1**
  - Spring Data JPA
  - Spring Web MVC
  - Spring Boot DevTools
- **MySQL 8.0**
- **Hibernate 7.2.0**
- **Lombok**
- **Maven**

## 📊 Database Schema

### Entreprise (Company)
| Field    | Type         | Constraints |
|----------|--------------|-------------|
| id       | INT          | PRIMARY KEY, AUTO_INCREMENT |
| intitule | VARCHAR(255) | UNIQUE, NOT NULL |
| ville    | VARCHAR(255) | NOT NULL |

### Employe (Employee)
| Field         | Type         | Constraints |
|---------------|--------------|-------------|
| id            | INT          | PRIMARY KEY, AUTO_INCREMENT |
| nom           | VARCHAR(255) | NOT NULL |
| qualite       | VARCHAR(255) | |
| anciennete    | INT          | |
| entreprise_id | INT          | FOREIGN KEY → entreprise(id) |

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+

### Installation

1. **Clone the repository:**
```bash
git clone https://github.com/YassineBenSaid329/spring-boot-exam-isitcom.git
cd spring-boot-exam-isitcom
```

2. **Configure MySQL Database:**

Create the database in MySQL Workbench:
```sql
CREATE DATABASE exam_isitcom CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. **Update `application.properties`:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/exam_isitcom
spring.datasource.username=your_username
spring.datasource.password=your_password
```

4. **Load sample data (optional):**

Run the SQL script located in `/database/sample_data.sql` to populate the database with test data.

5. **Build and run:**
```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8082`

## 📡 API Usage

### Add a New Employee

**Request:**
```http
POST http://localhost:8082/employes/add
Content-Type: application/json

{
    "nom": "Sami Zaidi",
    "qualite": "Développeur Senior",
    "anciennete": 6,
    "entreprise": {
        "id": 1
    }
}
```

**Response:**
```json
{
    "id": 16,
    "nom": "Sami Zaidi",
    "qualite": "Développeur Senior",
    "anciennete": 6,
    "entreprise": {
        "id": 1,
        "intitule": "TechCorp Solutions",
        "ville": "Tunis"
    }
}
```

### Search Employees by Company and Quality

**Request:**
```http
GET http://localhost:8082/employes/recherche1?intitule=TechCorp Solutions&qualite=Ingénieur Senior
```

**Response:**
```json
[
    {
        "id": 1,
        "nom": "Ahmed Ben Ali",
        "qualite": "Ingénieur Senior",
        "anciennete": 8,
        "entreprise": {
            "id": 1,
            "intitule": "TechCorp Solutions",
            "ville": "Tunis"
        }
    }
]
```

### Search Employees by Seniority

**Request:**
```http
GET http://localhost:8082/employes/recherche2/5
```

**Response:**
```json
[
    {
        "id": 3,
        "nom": "Mohamed Hamdi",
        "qualite": "Développeur",
        "anciennete": 3,
        "entreprise": {
            "id": 1,
            "intitule": "TechCorp Solutions",
            "ville": "Tunis"
        }
    },
    {
        "id": 7,
        "nom": "Karim Mejri",
        "qualite": "Développeur Junior",
        "anciennete": 1,
        "entreprise": {
            "id": 2,
            "intitule": "Digital Innovations",
            "ville": "Sfax"
        }
    }
]
```

## 📂 Project Structure

```
examen/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/learn/examen/
│   │   │       ├── entity/
│   │   │       │   ├── Entreprise.java
│   │   │       │   └── Employe.java
│   │   │       ├── repository/
│   │   │       │   ├── EntrepriseRepository.java
│   │   │       │   └── EmployeRepository.java
│   │   │       ├── service/
│   │   │       │   ├── IServiceEmploye.java
│   │   │       │   └── ServiceEmploye.java
│   │   │       ├── controller/
│   │   │       │   └── EmployeRestController.java
│   │   │       └── ExamenApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── database/
│   └── sample_data.sql
├── docs/
│   └── exam_statement.pdf
├── pom.xml
├── .gitignore
└── README.md
```

## 🎯 Key Learning Outcomes

- ✅ JPA entity relationships (OneToMany/ManyToOne)
- ✅ Spring Data JPA derived queries
- ✅ Service layer design pattern
- ✅ RESTful API development
- ✅ JSON serialization and circular reference handling
- ✅ Database schema design and constraints

## 📝 Exam Questions Covered

1. ✅ Entity modeling with bidirectional relationships
2. ✅ Unique constraints and validation
3. ✅ Custom repository queries (derived queries)
4. ✅ Service layer implementation
5. ✅ REST controller development with JSON handling

## 👨‍💻 Author

**Yassine Ben Said**
- GitHub: [@YassineBenSaid329](https://github.com/YassineBenSaid329)
- University: Institut Supérieur d'Informatique et des Techniques de Communication
- Program: 3LM

## 📄 License

This project is an academic exercise and is available for educational purposes.

## 🙏 Acknowledgments

- Institut Supérieur d'Informatique et des Techniques de Communication (ISI)
- University of Sousse
- Course Instructor: Amen Ajroud

---

⭐ If you find this project helpful, please give it a star!