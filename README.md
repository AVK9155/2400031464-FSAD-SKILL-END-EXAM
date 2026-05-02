# Transport Spring Boot Application
## Package: com.klef.fsad.exam | DB: fsadendexam

---

## Project Structure
```
com.klef.fsad.exam
├── TransportApplication.java       (Main Class)
├── model/
│   └── Transport.java              (Entity)
├── repository/
│   └── TransportRepository.java    (JPA Repository)
├── service/
│   ├── TransportService.java       (Interface)
│   └── TransportServiceImpl.java   (Implementation)
└── controller/
    └── TransportController.java    (REST Controller)
```

---

## Transport Entity Fields
| Field        | Type   | Constraint       |
|--------------|--------|------------------|
| transportId  | int    | Primary Key (Manual, NOT NULL) |
| name         | String | NOT NULL         |
| date         | String | NOT NULL         |
| status       | String | NOT NULL         |
| source       | String | NOT NULL         |
| destination  | String | NOT NULL         |
| vehicleType  | String | NOT NULL         |

---

## API Endpoints

### 1. POST - Add Transport
- **URL:** `http://localhost:8080/transport/add`
- **Method:** `POST`
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**
```json
{
    "transportId": 101,
    "name": "City Express",
    "date": "2024-12-01",
    "status": "Active",
    "source": "Hyderabad",
    "destination": "Vijayawada",
    "vehicleType": "Bus"
}
```
- **Success Response:** `Transport Added Successfully with ID: 101`

---

### 2. DELETE - Delete Transport
- **URL:** `http://localhost:8080/transport/delete/101`
- **Method:** `DELETE`
- **Success Response:** `Transport with ID 101 Deleted Successfully.`
- **Not Found Response:** `Transport with ID 101 Not Found.`

---

## Setup Instructions

1. **Create MySQL Database:**
```sql
CREATE DATABASE fsadendexam;
```

2. **Update application.properties** with your MySQL username/password.

3. **Run the application:**
```bash
mvn spring-boot:run
```

4. **Test using Postman** with the endpoints above.

---

## Git Commands to Push Code
```bash
git init
git add .
git commit -m "Initial commit - Transport Spring Boot Application"
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git push -u origin main
```
