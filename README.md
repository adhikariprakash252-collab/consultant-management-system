# Consultant Management System

## Overview

A comprehensive Spring Boot web application for managing consultant information with full CRUD operations, advanced
search capabilities, pagination, and REST APIs.

## ✨ Features

### Part A - Project Setup

- ✅ Spring Boot 4.1.0 application
- ✅ MySQL database integration
- ✅ Gradle build system

### Part B - Consultant Management

- ✅ Add consultants with validation (Name, Email, Phone, Technology, Experience)
- ✅ Server-side validation with detailed error messages
- ✅ Responsive consultant table with sorting
- ✅ Update consultant information
- ✅ Delete consultant records
- ✅ Search by Name, Technology, or Email
- ✅ Advanced pagination (10 items per page, customizable)

### Part C - User Interface

- ✅ Modern dashboard with consultant statistics
- ✅ Responsive design with Bootstrap 5
- ✅ Navigation menu for easy access
- ✅ Animated UI elements
- ✅ Error handling pages (404, 400, 500)

### Part D - Technical Implementation

- ✅ Layered Architecture (Controller → Service → Repository → Entity)
- ✅ Spring Data JPA for CRUD operations
- ✅ MySQL connectivity with Hibernate
- ✅ Comprehensive input validation
- ✅ Global exception handling
- ✅ DTO pattern for data transfer

### Bonus Features

- ✅ REST APIs (Full CRUD + Search)
- ✅ Pagination and Sorting
- ✅ Unit Tests with Mockito
- ✅ Docker support

## 🏗️ Project Structure

```
consultant-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/prakash/consultant_management_system/
│   │   │   ├── entity/
│   │   │   │   └── Consultant.java          # Entity class with JPA annotations
│   │   │   ├── repository/
│   │   │   │   └── ConsultantRepository.java # Data access layer
│   │   │   ├── service/
│   │   │   │   └── ConsultantService.java    # Business logic layer
│   │   │   ├── controller/
│   │   │   │   ├── ConsultantWebController.java  # Web MVC controller
│   │   │   │   └── ConsultantRestController.java # REST API controller
│   │   │   ├── dto/
│   │   │   │   └── ConsultantDTO.java       # Data transfer object
│   │   │   ├── exception/
│   │   │   │   ├── ConsultantNotFoundException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── ConsultantManagementSystemApplication.java
│   │   └── resources/
│   │       ├── application.properties        # Spring Boot configuration
│   │       ├── templates/
│   │       │   ├── index.html               # Dashboard
│   │       │   ├── consultants/
│   │       │   │   ├── list.html            # Consultant list page
│   │       │   │   ├── form.html            # Add/Edit form
│   │       │   │   └── search-results.html  # Search results
│   │       │   └── error/
│   │       │       ├── 400.html
│   │       │       ├── 404.html
│   │       │       └── 500.html
│   │       └── static/
│   ├── test/
│   │   ├── java/com/prakash/consultant_management_system/
│   │   │   ├── service/
│   │   │   │   └── ConsultantServiceTest.java
│   │   │   ├── controller/
│   │   │   └── repository/
│   └── ConsultantManagementSystemApplicationTests.java
├── build.gradle                 # Gradle build configuration
├── database.sql                 # Database schema and sample data
├── README.md                    # This file
└── Dockerfile                   # Docker configuration
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Gradle 8.0 or higher
- Git

### Installation

#### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/consultant-management-system.git
cd consultant-management-system
```

#### 2. Database Setup

```bash
# Login to MySQL
mysql -u root -p

# Run the SQL script
source database.sql;

# Or copy and paste the contents of database.sql
```

#### 3. Configure Application Properties

Edit `src/main/resources/application.properties`:

```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/consultant_db
spring.datasource.username=root
spring.datasource.password=your_password
```

#### 4. Build the Application

```bash
# Using Gradle
./gradlew build

# Or on Windows
gradlew.bat build
```

#### 5. Run the Application

```bash
# Using Gradle
./gradlew bootRun

# Or run the JAR file
java -jar build/libs/consultant-management-system-0.0.1-SNAPSHOT.jar
```

#### 6. Access the Application

Open your browser and navigate to:

```
http://localhost:8080
```

## 📋 API Documentation

### Base URL

```
http://localhost:8080/api/consultants
```

### Endpoints

#### 1. Get All Consultants (Paginated)

```
GET /api/consultants?page=0&size=10&sortBy=id&direction=DESC
```

**Response:**

```json
{
  "content": [...],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 50,
  "totalPages": 5,
  "isLast": false
}
```

#### 2. Get Consultant by ID

```
GET /api/consultants/{id}
```

**Response:**

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1-234-567-8900",
  "technology": "Java",
  "experience": 5,
  "createdAt": 1704067200000,
  "updatedAt": 1704067200000
}
```

#### 3. Create Consultant

```
POST /api/consultants
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1-234-567-8900",
  "technology": "Java",
  "experience": 5
}
```

#### 4. Update Consultant

```
PUT /api/consultants/{id}
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1-234-567-8900",
  "technology": "Java",
  "experience": 6
}
```

#### 5. Delete Consultant

```
DELETE /api/consultants/{id}
```

#### 6. Search Consultants

```
GET /api/consultants/search?searchTerm=java&page=0&size=10
```

#### 7. Get Total Count

```
GET /api/consultants/count
```

**Response:**

```json
{
  "totalConsultants": 50
}
```

## 🎨 Web Interface

### Dashboard (`/`)

- Displays total consultant count
- Shows quick statistics
- Navigation to all features

### Consultants List (`/consultants`)

- Table view of all consultants
- Pagination controls
- Edit and Delete buttons
- Sortable columns (Name, Email, Technology, Experience)

### Add Consultant (`/consultants/add`)

- Form to add new consultant
- Server-side validation
- Error messages displayed inline

### Edit Consultant (`/consultants/edit/{id}`)

- Form to update existing consultant
- Pre-filled with current data
- Same validation as create

### Search (`/consultants/search`)

- Search by Name, Technology, or Email
- Results with pagination
- Sort options

## 🧪 Testing

### Run Unit Tests

```bash
# Run all tests
./gradlew test

# Run specific test class
./gradlew test --tests ConsultantServiceTest
```

### Test Coverage

- ✅ Create Consultant (duplicate email validation)
- ✅ Get Consultant by ID
- ✅ Update Consultant
- ✅ Delete Consultant
- ✅ Search Consultants
- ✅ Exception handling

## 📝 Validation Rules

### Consultant Fields

| Field      | Rules                                |
|------------|--------------------------------------|
| Name       | Required, 2-100 characters           |
| Email      | Required, valid email format, unique |
| Phone      | Required, valid phone number format  |
| Technology | Required, 2-50 characters            |
| Experience | Required, 0-70 years, numeric        |

## 🐳 Docker Support

### Build Docker Image

```bash
docker build -t consultant-management-system .
```

### Run Docker Container

```bash
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/consultant_db \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=password \
  consultant-management-system
```

## 🔧 Technologies Used

- **Backend Framework**: Spring Boot 4.1.0
- **Java Version**: 17
- **Database**: MySQL 8.0
- **ORM**: Hibernate/JPA
- **Frontend**: Thymeleaf, Bootstrap 5
- **Build Tool**: Gradle
- **Testing**: JUnit 5, Mockito
- **Web Server**: Tomcat (embedded)

## 📊 Database Schema

### Consultants Table

```sql
CREATE TABLE consultants (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20) NOT NULL,
    technology VARCHAR(50) NOT NULL,
    experience INT NOT NULL,
    created_at BIGINT NOT NULL,
    updated_at BIGINT,
    INDEX idx_name (name),
    INDEX idx_technology (technology),
    INDEX idx_email (email)
);
```

## 🛠️ Configuration

### application.properties

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/consultant_db
spring.datasource.username=root
spring.datasource.password=

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Thymeleaf
spring.thymeleaf.cache=false
```

## 📱 Responsive Design

The application is fully responsive and works on:

- Desktop (1920px and above)
- Tablet (768px to 1919px)
- Mobile (below 768px)

## 🔐 Security Features

- ✅ Input validation on all fields
- ✅ SQL injection prevention (parameterized queries via JPA)
- ✅ CSRF protection (Spring Security enabled)
- ✅ XSS prevention (Thymeleaf escaping)
- ✅ Error information hiding (custom error pages)

## 🐛 Error Handling

### Exception Handling

- **ConsultantNotFoundException**: Thrown when consultant doesn't exist
- **IllegalArgumentException**: Thrown for duplicate emails
- **Global Exception Handler**: Catches and handles all exceptions gracefully

### Error Pages

- **400**: Bad Request
- **404**: Not Found
- **500**: Server Error

## 📈 Performance Features

- ✅ Pagination (10 items per page)
- ✅ Database indexing on frequently queried columns
- ✅ Lazy loading for relationships
- ✅ Query optimization
- ✅ Caching for static assets

## 🚀 Future Enhancements

- [ ] Spring Security with role-based access control
- [ ] Email notifications
- [ ] Export to PDF/Excel functionality
- [ ] Advanced reporting
- [ ] Multi-language support
- [ ] OAuth2 authentication
- [ ] Elasticsearch integration

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💼 Author

**Prakash**

- Email: prakash@example.com
- GitHub: [@yourusername](https://github.com/yourusername)

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## ❓ FAQ

### Q: How do I reset the database?

A: Run the `database.sql` script again, which will recreate all tables and insert sample data.

### Q: Can I change the port?

A: Yes, edit `application.properties` and change `server.port=8080` to your desired port.

### Q: How do I enable SQL logging?

A: Set `spring.jpa.show-sql=true` in `application.properties` (already enabled).

### Q: How do I run tests?

A: Use `./gradlew test` to run all unit tests.

### Q: Is there a production build?

A: Yes, run `./gradlew build -Pprod` for production-ready build.

## 📞 Support

For issues, questions, or suggestions, please open an issue on GitHub or contact the author.

## 🎯 Checklist for Submission

- ✅ Source code (complete and well-structured)
- ✅ SQL script (database.sql)
- ✅ README (this file)
- ✅ Screenshots information (see SCREENSHOTS.md)
- ✅ GitHub repository link (configure git remote)
- ✅ Unit tests
- ✅ REST APIs
- ✅ Pagination and sorting
- ✅ Docker support

---

**Last Updated**: 2024 **Version**: 1.0.0
