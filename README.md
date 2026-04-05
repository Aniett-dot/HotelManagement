# HotelManagement

HotelManagement is a web application for hotel booking management.

Users can register and log in, check room availability, select the number of guests and room type, and book the room they are interested in. 
During the reservation process, users can also add extra services (utilities) to their booking. 
The system calculates the final total price, and the user can view all selected services inside the cart before completing the payment.

## Main Features
- User registration and login
- Room availability check
- Room booking with guest number and room type selection
- Add extra services to the reservation
- Cart view with selected services
- Final price calculation

## Tech Stack
- Frontend: Angular
- Backend: Spring Boot (Java)
- Database: PostgreSQL
- Tools: IntelliJ IDEA, Visual Studio Code, pgAdmin

## How to Run the Project
### 1. Start Database (Docker)
This will start PostgreSQL and pgAdmin. 
Make sure Docker Desktop is running, then start the containers:

```bash
docker compose up -d

### 2. Backend (Spring Boot)
Open the backend project in IntelliJ and run the main class: HotelApplication.java
(Spring Boot will start on port 8080

### 3.Run Frontend (Angular)
Open the frontend folder in Visual Studio Code and run:
npm install
ng serve -o


