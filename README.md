# 🚌 Bus Ticket Booking System (RedBus Clone)

A full-stack online bus ticket booking web application built with *Java 17, **Spring Boot, **MySQL, and **HTML/CSS/JavaScript*. It enables users to search buses by route and travel date, view real-time seat availability, book tickets with concurrency protection, and manage or cancel existing reservations.

---

## ✨ Key Features

* *Admin Bus Management:* Add new bus schedules with route details (Source, Destination), travel dates, departure times, ticket pricing, and total seat capacity.
* *Route & Date Search:* Filter available buses by source city, destination city, and travel date, or view all active bus schedules.
* *Interactive Seat Selection UI:* Visual seat grid displaying available (green) and booked (disabled) seats in real time.
* *Concurrency & Double-Booking Prevention:* Implemented @Transactional service methods and @Version optimistic locking on Bus entities to prevent simultaneous duplicate bookings for the same seat.
* *Booking History & Cancellation:* Look up confirmed bookings using passenger email and cancel tickets with automatic seat count restoration.

---

## 🛠️ Tech Stack

* *Backend:* Java 17, Spring Boot (Spring Web, Spring Data JPA)
* *Database:* MySQL 8+
* *Frontend:* HTML5, CSS3, Vanilla JavaScript (Fetch API)
* *Build Tool:* Apache Maven

---

## 🔌 REST API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| POST | /api/buses | Add a new bus schedule (Admin) |
| GET | /api/buses | Retrieve all available buses |
| GET | /api/buses/search?source=&destination=&date= | Search buses by route and date |
| GET | /api/buses/{busId}/booked-seats | Get list of already booked seat numbers |
| POST | /api/bookings | Book a seat for a passenger |
| GET | /api/bookings?email= | Fetch booking history by passenger email |
| PUT | /api/bookings/{bookingId}/cancel | Cancel a confirmed ticket and release seat |

---

## 🚀 How to Run Locally

### 1. Prerequisites
* Java 17 or higher
* MySQL 8+
* Maven 3.8+

### 2. Database Setup
Create a MySQL database named bus_booking_db:
sql
CREATE DATABASE bus_booking_db;


### 3. Configure Application Properties
Update src/main/resources/application.properties with your MySQL credentials:
properties
server.port=8082
spring.datasource.url=jdbc:mysql://localhost:3306/bus_booking_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


### 4. Run the Application
Run BusTicketBookingApplication.java from your IDE (Eclipse/IntelliJ) or via Maven:
bash
mvn spring-boot:run

Open your browser and visit *http://localhost:8082*.
