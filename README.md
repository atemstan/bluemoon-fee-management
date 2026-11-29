# BlueMoon Apartment Fee & Resident Management

Web application built with **Spring Boot**, **ReactJS**, and **MySQL** for the BlueMoon Apartment Management Board.

## 1. Database Setup
1. Start MySQL Server.
2. Run `database/schema.sql`, then run `database/seed.sql`.

## 2. Backend Setup (`backend/`)
1. Copy `src/main/resources/application.properties.example` to `src/main/resources/application-local.properties` and set your MySQL credentials.
2. Run with the local profile:
   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=local
   ```

## 3. Frontend Setup (`frontend/`)
1. Install dependencies and start the dev server:
   ```bash
   npm install
   npm run dev
   ```

## 4. Sample Login Account
* **Username:** `admin`
* **Password:** `Admin@123`
