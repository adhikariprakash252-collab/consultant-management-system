# Consultant Management System - API Documentation

## REST API Endpoints

### Base URL
```
http://localhost:8080/api/consultants
```

## Endpoints

### 1. Get All Consultants with Pagination
**Endpoint:** `GET /api/consultants`

**Query Parameters:**
- `page` (int, default: 0) - Page number (0-indexed)
- `size` (int, default: 10) - Number of items per page
- `sortBy` (string, default: "id") - Field to sort by (id, name, email, technology, experience)
- `direction` (string, default: "DESC") - Sort direction (ASC or DESC)

**Example Request:**
```bash
curl -X GET "http://localhost:8080/api/consultants?page=0&size=10&sortBy=name&direction=ASC"
```

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john.doe@example.com",
      "phone": "+1-234-567-8900",
      "technology": "Java",
      "experience": 5,
      "createdAt": 1704067200000,
      "updatedAt": 1704067200000
    }
  ],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 50,
  "totalPages": 5,
  "isLast": false
}
```

---

### 2. Get Consultant by ID
**Endpoint:** `GET /api/consultants/{id}`

**Path Parameters:**
- `id` (long, required) - Consultant ID

**Example Request:**
```bash
curl -X GET "http://localhost:8080/api/consultants/1"
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "+1-234-567-8900",
  "technology": "Java",
  "experience": 5,
  "createdAt": 1704067200000,
  "updatedAt": 1704067200000
}
```

**Response (404 Not Found):**
```json
{
  "error": "Consultant not found with id: 999"
}
```

---

### 3. Create New Consultant
**Endpoint:** `POST /api/consultants`

**Request Body (application/json):**
```json
{
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "phone": "+1-987-654-3210",
  "technology": "Python",
  "experience": 7
}
```

**Example Request:**
```bash
curl -X POST "http://localhost:8080/api/consultants" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "phone": "+1-987-654-3210",
    "technology": "Python",
    "experience": 7
  }'
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "Consultant created successfully",
  "data": {
    "id": 7,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "phone": "+1-987-654-3210",
    "technology": "Python",
    "experience": 7,
    "createdAt": 1704067200000,
    "updatedAt": 1704067200000
  }
}
```

**Response (400 Bad Request - Validation Error):**
```json
{
  "success": false,
  "message": "Validation failed"
}
```

**Response (400 Bad Request - Duplicate Email):**
```json
{
  "success": false,
  "message": "Email already exists"
}
```

---

### 4. Update Consultant
**Endpoint:** `PUT /api/consultants/{id}`

**Path Parameters:**
- `id` (long, required) - Consultant ID

**Request Body (application/json):**
```json
{
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "phone": "+1-987-654-3210",
  "technology": "Python",
  "experience": 8
}
```

**Example Request:**
```bash
curl -X PUT "http://localhost:8080/api/consultants/1" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "phone": "+1-987-654-3210",
    "technology": "Python",
    "experience": 8
  }'
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Consultant updated successfully",
  "data": {
    "id": 1,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "phone": "+1-987-654-3210",
    "technology": "Python",
    "experience": 8,
    "createdAt": 1704067200000,
    "updatedAt": 1704153600000
  }
}
```

---

### 5. Delete Consultant
**Endpoint:** `DELETE /api/consultants/{id}`

**Path Parameters:**
- `id` (long, required) - Consultant ID

**Example Request:**
```bash
curl -X DELETE "http://localhost:8080/api/consultants/1"
```

**Response (200 OK):**
```json
{
  "success": "true",
  "message": "Consultant deleted successfully"
}
```

---

### 6. Search Consultants
**Endpoint:** `GET /api/consultants/search`

**Query Parameters:**
- `searchTerm` (string, optional) - Search term to find in name, technology, or email
- `page` (int, default: 0) - Page number
- `size` (int, default: 10) - Number of items per page
- `sortBy` (string, default: "id") - Field to sort by
- `direction` (string, default: "DESC") - Sort direction

**Example Request:**
```bash
curl -X GET "http://localhost:8080/api/consultants/search?searchTerm=Java&page=0&size=10"
```

**Response (200 OK):**
```json
{
  "content": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john.doe@example.com",
      "phone": "+1-234-567-8900",
      "technology": "Java",
      "experience": 5,
      "createdAt": 1704067200000,
      "updatedAt": 1704067200000
    }
  ],
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 5,
  "totalPages": 1,
  "isLast": true,
  "searchTerm": "Java"
}
```

---

### 7. Get Total Consultant Count
**Endpoint:** `GET /api/consultants/count`

**Example Request:**
```bash
curl -X GET "http://localhost:8080/api/consultants/count"
```

**Response (200 OK):**
```json
{
  "totalConsultants": 50
}
```

---

## Validation Rules

### Request Validation

All fields are validated on the server side:

| Field | Rules | Example |
|-------|-------|---------|
| name | Required, 2-100 characters | "John Doe" |
| email | Required, valid email format, unique | "john@example.com" |
| phone | Required, valid phone format | "+1-234-567-8900" |
| technology | Required, 2-50 characters | "Java" |
| experience | Required, 0-70 years (integer) | 5 |

---

## Error Responses

### 400 - Bad Request
```json
{
  "success": false,
  "message": "Validation failed or duplicate email"
}
```

### 404 - Not Found
```json
{
  "error": "Consultant not found with id: 999"
}
```

### 500 - Internal Server Error
```json
{
  "error": "An unexpected error occurred"
}
```

---

## HTTP Status Codes

| Code | Description |
|------|-------------|
| 200 | OK - Request succeeded |
| 201 | Created - Resource created successfully |
| 400 | Bad Request - Validation error or duplicate email |
| 404 | Not Found - Resource not found |
| 500 | Internal Server Error - Server error |

---

## Pagination

All list endpoints support pagination:

- `page`: Zero-indexed page number (0, 1, 2, ...)
- `size`: Number of items per page (default: 10)
- `pageNumber`: Returned in response
- `totalPages`: Returned in response
- `totalElements`: Returned in response
- `isLast`: Returned in response (true if last page)

**Example:**
```bash
# Get page 2 with 20 items per page
curl -X GET "http://localhost:8080/api/consultants?page=2&size=20"
```

---

## Sorting

All list endpoints support sorting:

- `sortBy`: Field name to sort by (id, name, email, technology, experience)
- `direction`: Sort direction (ASC for ascending, DESC for descending)

**Example:**
```bash
# Sort by name in ascending order
curl -X GET "http://localhost:8080/api/consultants?sortBy=name&direction=ASC"
```

---

## Search

Search across multiple fields:

- Searches in: Name, Technology, Email
- Case-insensitive
- Partial matches supported

**Example:**
```bash
# Search for consultants with "java" in name, technology, or email
curl -X GET "http://localhost:8080/api/consultants/search?searchTerm=java"
```

---

## Rate Limiting

No rate limiting is currently implemented. Future versions may include this feature.

---

## Authentication

Currently, no authentication is required. Future versions will implement JWT-based authentication.

---

## CORS

CORS is enabled for all origins. Configure in production environment as needed.

---

## Testing Endpoints

### Using cURL
```bash
# Get all consultants
curl -X GET "http://localhost:8080/api/consultants"

# Create consultant
curl -X POST "http://localhost:8080/api/consultants" \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","email":"test@example.com","phone":"123","technology":"Java","experience":5}'

# Get consultant by ID
curl -X GET "http://localhost:8080/api/consultants/1"

# Update consultant
curl -X PUT "http://localhost:8080/api/consultants/1" \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated","email":"test@example.com","phone":"123","technology":"Java","experience":6}'

# Delete consultant
curl -X DELETE "http://localhost:8080/api/consultants/1"

# Search
curl -X GET "http://localhost:8080/api/consultants/search?searchTerm=java"

# Get count
curl -X GET "http://localhost:8080/api/consultants/count"
```

### Using Postman
1. Import the API endpoints into Postman
2. Set base URL: `http://localhost:8080/api/consultants`
3. Create requests for each endpoint
4. Test with different parameters

---

## Changelog

### Version 1.0.0
- Initial release with full CRUD operations
- REST APIs with pagination and sorting
- Search functionality
- Unit tests
- Docker support

---

**Last Updated**: 2024
**Version**: 1.0.0
