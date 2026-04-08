# AgriConnect Backend API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication
Currently using basic credential validation. Token-based authentication (JWT) can be implemented.

---

## User Management Endpoints

### 1. Register User
**POST** `/users/register`

**Request Body:**
```json
{
  "name": "John Farmer",
  "email": "john@email.com",
  "password": "secure_password",
  "phone": "+91-9999999999",
  "address": "Village, District, State",
  "role": "FARMER"
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "name": "John Farmer",
    "email": "john@email.com",
    "phone": "+91-9999999999",
    "address": "Village, District, State",
    "role": "FARMER",
    "isActive": true,
    "profileImage": null
  },
  "timestamp": "2024-01-15T10:30:45"
}
```

### 2. User Login
**POST** `/users/login`

**Request Body:**
```json
{
  "email": "john@email.com",
  "password": "secure_password"
}
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "userId": 1,
    "name": "John Farmer",
    "email": "john@email.com",
    "role": "FARMER",
    "message": "Login successful",
    "success": true
  },
  "timestamp": "2024-01-15T10:30:45"
}
```

### 3. Get All Users
**GET** `/users`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Users retrieved successfully",
  "data": [
    {
      "id": 1,
      "name": "John Farmer",
      "email": "john@email.com",
      "phone": "+91-9999999999",
      "address": "Village, District, State",
      "role": "FARMER",
      "isActive": true,
      "profileImage": null
    }
  ],
  "timestamp": "2024-01-15T10:30:45"
}
```

### 4. Get User by ID
**GET** `/users/{id}`

**Parameter:** `id` (Integer)

**Response (200 OK):** Same as above with single user

### 5. Get Users by Role
**GET** `/users/role/{role}`

**Parameter:** `role` (FARMER, EXPERT, PUBLIC, ADMIN)

**Response (200 OK):** List of users with specified role

### 6. Get Active Users
**GET** `/users/active/all`

**Response (200 OK):** List of active users

### 7. Update User
**PUT** `/users/{id}`

**Request Body:**
```json
{
  "name": "Updated Name",
  "phone": "+91-8888888888",
  "address": "New Address",
  "profileImage": "image_url"
}
```

**Response (200 OK):** Updated user object

### 8. Deactivate User
**PUT** `/users/{id}/deactivate`

**Response (200 OK):** Success message

### 9. Delete User
**DELETE** `/users/{id}`

**Response (200 OK):** Success message

---

## Agricultural Schemes Endpoints

### 1. Create Scheme
**POST** `/schemes`

**Request Body:**
```json
{
  "title": "PM-KISAN",
  "description": "Pradhan Mantri Kisan Samman Nidhi Yojana",
  "image": "scheme_image_url",
  "details": "Scheme provides Rs. 6000 per year to eligible farmers",
  "eligibility": "Small and marginal farmers with landholding up to 2 hectares",
  "benefits": "Rs. 6000 per year in three installments",
  "applicationProcess": "Apply online at pmkisan.gov.in"
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "Scheme created successfully",
  "data": {
    "id": 1,
    "title": "PM-KISAN",
    "description": "Pradhan Mantri Kisan Samman Nidhi Yojana",
    "image": "scheme_image_url",
    "details": "Scheme provides Rs. 6000 per year to eligible farmers",
    "eligibility": "Small and marginal farmers with landholding up to 2 hectares",
    "benefits": "Rs. 6000 per year in three installments",
    "applicationProcess": "Apply online at pmkisan.gov.in",
    "isActive": true
  },
  "timestamp": "2024-01-15T10:30:45"
}
```

### 2. Get All Schemes
**GET** `/schemes`

### 3. Get Scheme by ID
**GET** `/schemes/{id}`

### 4. Get Active Schemes
**GET** `/schemes/active/all`

### 5. Search Schemes
**GET** `/schemes/search/{keyword}`

**Example:** `GET /schemes/search/PM-KISAN`

### 6. Update Scheme
**PUT** `/schemes/{id}`

**Request Body:** Same as create, with updates

### 7. Deactivate Scheme
**PUT** `/schemes/{id}/deactivate`

### 8. Delete Scheme
**DELETE** `/schemes/{id}`

---

## Expert Services Endpoints

### 1. Create Expert Service
**POST** `/expert-services`

**Request Body:**
```json
{
  "title": "Crop Advisory",
  "description": "Expert consultation for crop selection and farming practices",
  "image": "service_image_url",
  "details": "One-on-one consultation with certified agricultural expert",
  "price": 500.00,
  "duration": "1 hour",
  "expertId": 2
}
```

**Response (201 Created):** Expert service object

### 2. Get All Services
**GET** `/expert-services`

### 3. Get Service by ID
**GET** `/expert-services/{id}`

### 4. Get Services by Expert ID
**GET** `/expert-services/expert/{expertId}`

### 5. Get Active Services
**GET** `/expert-services/active/all`

### 6. Search Services
**GET** `/expert-services/search/{keyword}`

### 7. Update Service
**PUT** `/expert-services/{id}`

### 8. Deactivate Service
**PUT** `/expert-services/{id}/deactivate`

### 9. Delete Service
**DELETE** `/expert-services/{id}`

---

## Public Programs Endpoints

### 1. Create Program
**POST** `/public-programs`

**Request Body:**
```json
{
  "title": "Soil Health Camp",
  "description": "Free soil testing and health awareness program",
  "image": "program_image_url",
  "details": "Comprehensive soil analysis and recommendations",
  "location": "Village, District",
  "date": "2024-02-15",
  "organizer": "Agricultural Department"
}
```

**Response (201 Created):** Program object

### 2. Get All Programs
**GET** `/public-programs`

### 3. Get Program by ID
**GET** `/public-programs/{id}`

### 4. Get Active Programs
**GET** `/public-programs/active/all`

### 5. Search Programs
**GET** `/public-programs/search/{keyword}`

### 6. Update Program
**PUT** `/public-programs/{id}`

### 7. Deactivate Program
**PUT** `/public-programs/{id}/deactivate`

### 8. Delete Program
**DELETE** `/public-programs/{id}`

---

## Contact Endpoints

### 1. Submit Contact Message
**POST** `/contacts`

**Request Body:**
```json
{
  "name": "User Name",
  "email": "user@email.com",
  "subject": "Query about schemes",
  "message": "I want information about PM-KISAN scheme"
}
```

**Response (201 Created):** Contact object with status PENDING

### 2. Get All Contacts
**GET** `/contacts`

### 3. Get Contact by ID
**GET** `/contacts/{id}`

### 4. Get Contacts by Status
**GET** `/contacts/status/{status}`

**Parameter:** `status` (PENDING, REVIEWED, REPLIED, CLOSED)

### 5. Get Pending Contacts
**GET** `/contacts/pending/all`

### 6. Reply to Contact
**PUT** `/contacts/{id}/reply`

**Request Body:**
```json
"Thank you for reaching out. Here's the information..."
```

**Response:** Updated contact with REPLIED status

### 7. Mark Contact as Reviewed
**PUT** `/contacts/{id}/mark-reviewed`

**Response:** Updated contact with REVIEWED status

### 8. Delete Contact
**DELETE** `/contacts/{id}`

---

## Health Check Endpoint

### Health Status
**GET** `/health`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "AgriConnect Backend API is running",
  "data": "Server Status: Online",
  "timestamp": "2024-01-15T10:30:45"
}
```

---

## Error Handling

### Error Response Format
```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "timestamp": "2024-01-15T10:30:45"
}
```

### Common Error Codes

- **400 Bad Request:** Invalid input data
- **401 Unauthorized:** Invalid credentials
- **404 Not Found:** Resource not found
- **409 Conflict:** User already exists
- **500 Internal Server Error:** Server error

---

## Request Headers

All requests should include:
```
Content-Type: application/json
```

---

## Response Format

All API responses follow this format:
```json
{
  "success": boolean,
  "message": "Description of response",
  "data": object | array | null,
  "timestamp": "ISO 8601 datetime"
}
```

---

## Rate Limiting

Currently no rate limiting. Rate limiting can be implemented as needed.

---

## CORS

Cross-Origin Resource Sharing is enabled for all origins. For production, specify allowed origins in `CorsConfig.java`.

---

## Deployment Notes

- Ensure MySQL database is running
- Update database credentials in `application.properties`
- API runs on `http://localhost:8080` by default
- To change port, modify `server.port` in `application.properties`

---
