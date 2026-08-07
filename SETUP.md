# Setup Guide - Consultant Management System

Complete step-by-step guide to set up and run the Consultant Management System.

## Prerequisites

Before you begin, ensure you have the following installed:

### Required Software

- **Java Development Kit (JDK) 17+**
    - Download from: https://www.oracle.com/java/technologies/downloads/
    - Or use OpenJDK: https://openjdk.org/

- **MySQL Server 8.0+**
    - Download from: https://www.mysql.com/downloads/mysql/
    - Or use MariaDB: https://mariadb.org/

- **Gradle 8.0+**
    - Download from: https://gradle.org/releases/
    - Or let the project use the included wrapper (gradlew)

- **Git** (optional, for cloning the repository)
    - Download from: https://git-scm.com/

### Recommended Tools

- **IDE**: IntelliJ IDEA, VS Code, or Eclipse
- **API Testing**: Postman or cURL
- **Database Tool**: MySQL Workbench or DBeaver

## Installation Steps

### Step 1: Verify Prerequisites

```bash
# Check Java
java -version

# Check MySQL
mysql --version

# Check Gradle (optional, if not using wrapper)
gradle --version
```

Expected output:

```
java version "17.0.1" (or higher)
mysql  Ver 8.0.32 (or higher)
Gradle (optional)
```

### Step 2: Clone the Repository

Using Git:

```bash
git clone https://github.com/yourusername/consultant-management-system.git
cd consultant-management-system
```

Or download as ZIP and extract.

### Step 3: Database Configuration

#### 3.1 Start MySQL Server

**On macOS (using Homebrew):**

```bash
brew services start mysql
```

**On Windows:**

```bash
# Use MySQL Installer or
mysql -u root
```

**On Linux:**

```bash
sudo systemctl start mysql
```

#### 3.2 Create Database and Import Data

```bash
# Login to MySQL
mysql -u root -p

# Enter password (if any)
# Then run in MySQL shell:
CREATE DATABASE IF NOT EXISTS consultant_db;
USE consultant_db;
SOURCE database.sql;
```

Or use the SQL script directly:

```bash
mysql -u root -p consultant_db < database.sql
```

#### 3.3 Verify Database

```bash
mysql -u root -p
USE consultant_db;
SHOW TABLES;
SELECT COUNT(*) FROM consultants;
```

Expected: Should show 6 sample consultants

### Step 4: Configure Application

Edit `src/main/resources/application.properties`:

```properties
# Current configuration:
spring.datasource.url=jdbc:mysql://localhost:3306/consultant_db
spring.datasource.username=root
spring.datasource.password=

# If your MySQL has a password, change to:
spring.datasource.password=your_mysql_password

# If MySQL is on a different host:
spring.datasource.url=jdbc:mysql://your_host:3306/consultant_db
```

### Step 5: Build the Project

```bash
# Navigate to project directory
cd consultant-management-system

# Clean and build (skip tests initially)
./gradlew clean build -x test

# Or on Windows:
gradlew.bat clean build -x test
```

Expected output:

```
BUILD SUCCESSFUL in Xs
X actionable tasks: X executed
```

### Step 6: Run the Application

**Option 1: Using Gradle**

```bash
./gradlew bootRun
```

**Option 2: Using JAR file**

```bash
java -jar build/libs/consultant-management-system-0.0.1-SNAPSHOT.jar
```

**Option 3: Using IDE**

- Open project in IDE
- Run `ConsultantManagementSystemApplication.java` class
- Or use IDE's "Run" button

### Step 7: Access the Application

Open your browser and navigate to:

```
http://localhost:8080
```

You should see:

- Dashboard with total consultant count
- Navigation menu
- Quick action buttons

## Verification Steps

### 1. Dashboard Check

- URL: `http://localhost:8080`
- Expected: Dashboard page with "Total Consultants: 6"

### 2. View Consultants

- URL: `http://localhost:8080/consultants`
- Expected: Table with sample consultants (John Doe, Jane Smith, etc.)

### 3. Add Consultant

- URL: `http://localhost:8080/consultants/add`
- Fill form with test data:
    - Name: Test User
    - Email: test@example.com
    - Phone: 1234567890
    - Technology: Java
    - Experience: 5
- Click "Add Consultant"
- Expected: Redirected to list page with success message

### 4. Test API

```bash
# Get all consultants
curl http://localhost:8080/api/consultants

# Get count
curl http://localhost:8080/api/consultants/count

# Expected response:
# {"totalConsultants":7}
```

## Running Tests

### Run All Tests

```bash
./gradlew test
```

### Run Specific Test Class

```bash
./gradlew test --tests ConsultantServiceTest
```

### View Test Report

```bash
# After running tests
open build/reports/tests/test/index.html
```

## Troubleshooting

### Problem: "Connection refused" error

**Solution:**

1. Verify MySQL is running:
   ```bash
   mysql -u root -p
   ```

2. Check connection properties in `application.properties`

3. Ensure database exists:
   ```bash
   mysql -u root -p
   SHOW DATABASES;
   ```

### Problem: "Unknown database" error

**Solution:**

```bash
# Recreate database
mysql -u root -p consultant_db < database.sql
```

### Problem: "Access denied" for user 'root'

**Solution:**

1. Update password in `application.properties`
2. Reset MySQL password:
   ```bash
   mysql -u root --skip-password
   ALTER USER 'root'@'localhost' IDENTIFIED BY 'new_password';
   FLUSH PRIVILEGES;
   ```

### Problem: Port 8080 already in use

**Solution:**
Change port in `application.properties`:

```properties
server.port=8081
```

Then access at `http://localhost:8081`

### Problem: Build fails with "Cannot find Java installation"

**Solution:**

```bash
# Specify Java home
export JAVA_HOME=/path/to/java/home
./gradlew build

# Or update gradle.properties
echo "org.gradle.java.home=/path/to/java/home" >> gradle.properties
```

### Problem: "Gradle command not found"

**Solution:**
Use the included Gradle wrapper:

```bash
./gradlew build  # On Linux/Mac
gradlew.bat build  # On Windows
```

## Environment Variables (Optional)

For production, set environment variables:

```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/consultant_db
export SPRING_DATASOURCE_USERNAME=root
export SPRING_DATASOURCE_PASSWORD=password
export SERVER_PORT=8080

./gradlew bootRun
```

## Docker Setup (Alternative)

If you prefer Docker:

```bash
# Build Docker image
docker build -t consultant-management-system .

# Run with Docker Compose
docker-compose up

# Access at http://localhost:8080
```

## IDE Setup

### IntelliJ IDEA

1. Open project: File → Open → Select project folder
2. Wait for indexing
3. Run: Run → Run 'ConsultantManagementSystemApplication'
4. Or press Shift+F10

### VS Code

1. Open folder
2. Install Java Extension Pack
3. Open `ConsultantManagementSystemApplication.java`
4. Click "Run" above main method
5. Or press F5

### Eclipse

1. Import → Gradle → Existing Gradle Project
2. Select project folder
3. Right-click → Run As → Spring Boot App

## Development Tips

### Hot Reload

The application has DevTools enabled for automatic reload:

- Edit Java files: Auto-compiles and restarts
- Edit templates: Auto-reloads
- Edit CSS/JS: Browser auto-refreshes

### Enable SQL Logging

To see SQL queries, update `application.properties`:

```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Database Inspection

```bash
# Connect to MySQL
mysql -u root -p consultant_db

# View tables
SHOW TABLES;

# View consultants
SELECT * FROM consultants;

# View table structure
DESC consultants;
```

## Next Steps

1. **Read the README.md** for feature overview
2. **Check API.md** for API documentation
3. **Review SCREENSHOTS.md** for UI preview
4. **Run unit tests** to verify setup
5. **Create sample data** and test features
6. **Explore the codebase** to understand architecture

## Support

If you encounter issues:

1. Check this guide's Troubleshooting section
2. Review the README.md FAQ
3. Open an issue on GitHub
4. Contact: prakash@example.com

---

Happy coding! 🚀

**Last Updated**: 2024 **Version**: 1.0.0
