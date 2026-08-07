# Contributing to Consultant Management System

We welcome contributions to the Consultant Management System project! This document provides guidelines and instructions
for contributing.

## Code of Conduct

- Be respectful and inclusive
- Provide constructive feedback
- Focus on code, not individuals
- Help others learn and grow

## How to Contribute

### 1. Fork the Repository

```bash
# Fork on GitHub, then clone your fork
git clone https://github.com/yourusername/consultant-management-system.git
cd consultant-management-system
```

### 2. Create a Feature Branch

```bash
git checkout -b feature/AmazingFeature
# or
git checkout -b bugfix/IssueFix
```

### 3. Make Your Changes

- Follow the existing code style
- Write clear, descriptive commit messages
- Add tests for new features
- Update documentation as needed

### 4. Commit Your Changes

```bash
git add .
git commit -m "Add AmazingFeature - Brief description"
```

Follow commit message conventions:

- Use present tense ("Add feature" not "Added feature")
- Use imperative mood ("Move cursor to..." not "Moves cursor to...")
- Limit first line to 72 characters
- Reference issues when applicable

### 5. Push to Your Fork

```bash
git push origin feature/AmazingFeature
```

### 6. Submit a Pull Request

- Go to GitHub and create a Pull Request
- Provide a clear title and description
- Reference related issues
- Wait for review and feedback

## Development Setup

### Prerequisites

- Java 17+
- MySQL 8.0+
- Gradle 8.0+

### Local Setup

```bash
# Clone repository
git clone https://github.com/yourusername/consultant-management-system.git

# Setup database
mysql -u root -p
source database.sql

# Build project
./gradlew build

# Run application
./gradlew bootRun
```

### Run Tests

```bash
# All tests
./gradlew test

# Specific test class
./gradlew test --tests ConsultantServiceTest

# With coverage
./gradlew test jacocoTestReport
```

## Code Style Guidelines

### Java Conventions

- Use 4 spaces for indentation (not tabs)
- Follow Google Java Style Guide
- Use meaningful variable names
- Keep methods short and focused
- Write comments for complex logic

### Naming Conventions

- Classes: PascalCase (e.g., ConsultantService)
- Methods: camelCase (e.g., getConsultantById)
- Constants: UPPER_SNAKE_CASE (e.g., MAX_EXPERIENCE)
- Variables: camelCase (e.g., consultantName)

### Example Code

```java
// Good
public ConsultantDTO getConsultantById(Long id) {
    Consultant consultant = consultantRepository.findById(id)
            .orElseThrow(() -> new ConsultantNotFoundException("Consultant not found"));
    return convertToDTO(consultant);
}

// Bad
public ConsultantDTO get(Long id) {
    // No error handling
    return convertToDTO(consultantRepository.findById(id).get());
}
```

## Testing Guidelines

### Unit Tests

- Write tests for all business logic
- Use meaningful test names: `testCreateConsultant_Success`, `testGetById_NotFound`
- Mock external dependencies
- Test both success and failure cases

### Test Example

```java
@Test
void testCreateConsultant_Success() {
    // Arrange
    ConsultantDTO consultantDTO = new ConsultantDTO(...);
    
    // Act
    ConsultantDTO result = consultantService.createConsultant(consultantDTO);
    
    // Assert
    assertNotNull(result);
    assertEquals(consultantDTO.getName(), result.getName());
}
```

## Documentation

- Update README.md for user-facing changes
- Update API.md for API changes
- Add comments to complex logic
- Keep documentation in sync with code

## Commit Message Examples

```
# Feature
Add search by technology functionality
- Implement searchByTechnology method in repository
- Add search endpoint in REST controller
- Create search-results.html template

# Bug Fix
Fix duplicate email validation on update
- Check current consultant email before validation
- Only raise error for different emails

# Documentation
Update API documentation with pagination examples

# Refactor
Extract validation logic to separate method
- Reduces code duplication
- Improves readability
```

## Pull Request Process

1. **Ensure tests pass**
   ```bash
   ./gradlew test
   ```

2. **Build succeeds**
   ```bash
   ./gradlew build
   ```

3. **No conflicts**
    - Rebase with main branch if needed

4. **Clear description**
    - Explain what and why
    - Reference related issues
    - Describe testing performed

5. **Code review**
    - Respond to feedback
    - Make requested changes
    - Push updates to same branch

## Issue Guidelines

### Reporting Bugs

- Describe expected behavior
- Describe actual behavior
- Provide reproduction steps
- Include error messages/logs
- Specify environment (OS, Java version, etc.)

### Suggesting Features

- Explain the use case
- Describe desired behavior
- Provide examples if applicable
- Consider impact on existing features

### Example Bug Report

```
Title: Consultant email validation fails for subdomains

Description:
When adding a consultant with email like "john@mail.co.uk", 
validation fails incorrectly.

Steps to reproduce:
1. Go to /consultants/add
2. Enter email "john@mail.co.uk"
3. Submit form

Expected: Form submits successfully
Actual: Email validation error message displayed

Environment:
- OS: macOS 14.1
- Java: 17.0.1
- Browser: Chrome 120.0.0
```

## Review Process

- Code review by maintainers
- Feedback provided constructively
- Approved PRs will be merged
- Merged code appears in next release

## Release Process

Versions follow Semantic Versioning (MAJOR.MINOR.PATCH):

- MAJOR: Incompatible changes
- MINOR: New backwards-compatible features
- PATCH: Bug fixes

## Questions?

- Open a GitHub Discussion
- Ask in Pull Request comments
- Email: prakash@example.com

---

Thank you for contributing! 🎉
