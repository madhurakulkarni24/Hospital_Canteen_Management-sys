# Hospital Management Canteen Ordering System

Backend system built with Spring Boot for canteen ordering and ICU diet management.

For Windows setup (JDK, `JAVA_HOME`, Eclipse import, and wrapper commands), see:
- [how-to-run-on-windows.md](how-to-run-on-windows.md)

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok

## Modules
- Authentication (`/auth`)
- Menu management (`/menu`)
- Order management (`/orders`)
- ICU diet management (`/icu-diet`)

## Business Rules Enforced
- ICU patients cannot place normal food orders.
- Only `ADMIN` users can manage menu and ICU diets.
- Only `STAFF` users can update order status.
- Order status transition allowed only in this flow:
  `PREPARING -> READY -> DELIVERED`

## Run Instructions
1. Create MySQL user/database access and update `src/main/resources/application.properties`.
2. Build project:
   ```bash
   mvn clean install
   ```
3. Run application:
   ```bash
   mvn spring-boot:run
   ```
4. API base URL:
   `http://localhost:9090`
5. Swagger UI:
   `http://localhost:9090/swagger-ui/index.html`

## API Endpoints
- `POST /auth/register`
- `POST /auth/login`
- `GET /menu`
- `POST /menu?adminUserId={id}`
- `DELETE /menu/{id}?adminUserId={id}`
- `POST /orders`
- `GET /orders`
- `PUT /orders/{id}/status`
- `POST /icu-diet`
- `GET /icu-diet/{patientId}`
- `GET /patients`
- `GET /patients/{id}`
