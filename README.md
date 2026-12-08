
# Lab Booking Data Validator

A small full-stack assignment project:
- Spring Boot REST API reads `bookings.json` using Jackson.
- Detects duplicate booking IDs, invalid Indian mobile numbers, and missing mandatory fields.
- React + Vite displays booking results, summary counts, loading and error states.

## Requirements
- Java 17+
- Maven 3.8+
- Node.js 18+

## 1. Start the backend

Open a terminal:

```bash
cd backend
mvn spring-boot:run
```

API endpoint: `GET http://localhost:8080/api/bookings/validate`

The JSON dataset is at:
`backend/src/main/resources/bookings.json`

## 2. Start the frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the URL printed by Vite (usually http://localhost:5173).

## Validation rules
1. `bookingId`, `patientName`, `testName`, `bookingDate`, and `phoneNumber` are mandatory.
2. Phone number must match `^[6-9][0-9]{9}$` (10-digit Indian mobile format).
3. A repeated `bookingId` is marked as a duplicate on every occurrence.
4. A booking is valid only when it has no validation issues.

## Notes
- No database is required; the endpoint reads the supplied JSON file.
- If the API is unavailable, the React app displays an error and a Retry button.
- The dataset contains 20 records with intentional duplicate IDs, invalid phone numbers, and missing values.
