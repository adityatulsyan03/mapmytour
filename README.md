# Simple Tour Package API

A RESTful API built with Spring Boot to manage tour packages.

## Features

- Create tour packages
- List all tour packages  
- Get tour package by ID
- Input validation
- Error handling

## Tech Stack

- Java 21
- Spring Boot 3.5.4
- PostgreSQL
- Lombok
- Gradle

## Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd mapmytour
   ```

2. **Database Configuration**
   - PostgreSQL is already configured in `application.properties`
   - Database will be created automatically on first run

3. **Run the application**
   ```bash
   ./gradlew bootRun
   ```

4. **API will be available at:** `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tours` | Create tour package |
| GET | `/api/tours` | Get all tour packages |
| GET | `/api/tours/{id}` | Get tour package by ID |

## Sample Request

```json
{
  "image": "https://images.unsplash.com/photo-1598275277521-1885382d523a",
  "discountInPercentage": "17%",
  "title": "Himalayan Trek Adventure",
  "description": "14-day trek through the Himalayas",
  "duration": "14Days/13Nights",
  "actualPrice": "$1200",
  "discountedPrice": "$1000"
}
```

## Testing

Import the Postman collection from the project root to test all endpoints.