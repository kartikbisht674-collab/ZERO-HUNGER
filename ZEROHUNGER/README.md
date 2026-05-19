# Zero Hunger: Food Waste to Food Needy Connector

A simple full-stack web app where donors can post food with image, and NGOs can quickly accept it.

## Tech Stack

- Backend: Spring Boot (REST API)
- Database: MySQL
- Frontend: Separate HTML + CSS + JavaScript app in `frontend/`
- Image Upload: MultipartFile to `/uploads` folder

## Folder Structure

```text
ZEROHUNGER/
  frontend/
    index.html
    login.html
    register.html
    donor-dashboard.html
    ngo-dashboard.html
    add-food.html
    food-listing.html
    style.css
    app.js
  src/main/java/com/zerohunger/
    config/
    controller/
    dto/
    model/
    repository/
    service/
    ZeroHungerApplication.java
  src/main/resources/
    application.properties
    static/ (legacy embedded frontend)
  uploads/ (auto-created at runtime)
  pom.xml
```

## Database Design

`food_listings` table fields:

- `id`
- `donor_id`
- `food_name`
- `quantity`
- `expiry_time`
- `status`
- `image_url` (new)

Spring JPA is set to `ddl-auto=update`, so tables are created/updated automatically.

## Required APIs

- `POST /api/auth/register`
- `POST /api/auth/login`
- `POST /api/donor/add-food` (multipart form, includes image)
- `GET /api/foods`
- `POST /api/ngo/accept/{foodId}?ngoId=...`
- `POST /api/upload-image`

## Setup Instructions (Separate Frontend + Backend)

1. Create MySQL database (optional because `createDatabaseIfNotExist=true`):
   - `zero_hunger`
2. Open `src/main/resources/application.properties` and set:
   - `spring.datasource.username`
   - `spring.datasource.password`
3. Start backend:
   - `mvn spring-boot:run`
4. Start frontend (new terminal):
   - `cd frontend`
   - `python -m http.server 5500`
5. Open frontend:
   - `http://localhost:5500`

Backend API stays on:
- `http://localhost:8080`

## Easy User Flows

### Donor

1. Register/Login as `DONOR`
2. Open `Add Food`
3. Enter food name, quantity, expiry time, upload image
4. Submit

### NGO

1. Register/Login as `NGO`
2. Open `Find Food` / food listing
3. View image + details
4. Click `Accept`

## Notes

- Passwords are stored with BCrypt hashing.
- Role checks are applied in APIs (DONOR can add, NGO can accept).
- Uploaded files are available via `/uploads/<file-name>`.
