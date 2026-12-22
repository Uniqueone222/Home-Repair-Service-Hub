# Home Repair Service Hub

Home Repair Service Hub is a Spring Boot REST API for managing customer profiles and repair requests.

## Features

- Create and manage customer profiles
- Create and manage repair requests
- Associate repair requests with existing customer profiles
- Search profiles and repair requests by tag
- Find repair requests by owner
- Persistent PostgreSQL storage

## Technology

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- PostgreSQL
- Maven

## Requirements

- Java 17 or newer
- Maven, or the included Maven Wrapper
- PostgreSQL

## Database Setup

Create a PostgreSQL database named `home_repair_service_hub`.

Configure the connection using environment variables:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/home_repair_service_hub"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="postgres"
```

The default values in `application.properties` are:

```properties
DB_URL=jdbc:postgresql://localhost:5432/home_repair_service_hub
DB_USERNAME=postgres
DB_PASSWORD=postgres
```

JPA will update the database schema automatically with `spring.jpa.hibernate.ddl-auto=update`.

## Run the Application

From the project directory:

```powershell
.\mvnw.cmd spring-boot:run
```

The API will be available at `http://localhost:8080`.

## API Overview

### Customer Profiles

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/profiles` | Create a customer profile |
| GET | `/api/profiles` | List customer profiles |
| GET | `/api/profiles/{id}` | Get a customer profile |
| PUT | `/api/profiles/{id}` | Replace a customer profile |
| PATCH | `/api/profiles/{id}` | Update selected customer profile fields |
| GET | `/api/profiles/search?tag={tag}` | Search profiles by tag |

Example create request:

```json
{
  "name": "Sam Patel",
  "email": "sam@example.test",
  "description": "Customer in North District",
  "tags": ["north-district"]
}
```

### Repair Requests

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/listings` | Create a repair request |
| GET | `/api/listings` | List repair requests |
| GET | `/api/listings/{id}` | Get a repair request |
| PUT | `/api/listings/{id}` | Replace a repair request |
| PATCH | `/api/listings/{id}` | Update selected repair request fields |
| GET | `/api/listings/search?tag={tag}` | Search repair requests by tag |
| GET | `/api/listings/by-owner/{ownerId}` | Find repair requests by owner |

Example create request:

```json
{
  "title": "Leaking kitchen tap",
  "description": "Kitchen tap leaks at the base",
  "tags": ["plumbing"],
  "ownerId": 1
}
```

## Update Behavior

PUT replaces the editable fields of a resource.

PATCH updates only fields included in the request. Fields omitted or set to `null` are left unchanged.

Tag searches compare complete tags and ignore letter case.

## Tests

Run the test suite with:

```powershell
.\mvnw.cmd test
```
