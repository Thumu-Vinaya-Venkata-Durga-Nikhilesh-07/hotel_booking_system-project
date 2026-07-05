# Hotel Booking Management System

## Project Overview

The Hotel Booking Management System is a console-based Java application developed using Core Java, JDBC, and MySQL. It allows customers to search hotels, book rooms, and manage bookings, while administrators can manage hotels, rooms, and bookings.

---

## Technologies Used

- Java
- JDBC
- MySQL
- VS Code
- Object-Oriented Programming
- DAO Design Pattern

---

## Features

### Customer Module

- User Registration
- User Login
- Search Hotels by City
- View Available Rooms
- Book Rooms
- Automatic Total Amount Calculation
- Booking History
- Cancel Booking

### Admin Module

- Admin Login
- Add Hotel
- View Hotels
- Update Hotel
- Delete Hotel
- Add Room
- View Rooms
- Update Room
- Delete Room
- View All Bookings

---

## Business Logic

- Only available rooms can be booked.
- Total booking amount is calculated automatically:
  
  Total Amount = Price Per Night × Number of Days

- Booking a room changes its status to **Booked**.
- Cancelling a booking changes the room status back to **Available**.

---

## Database Tables

- users
- admin
- hotels
- rooms
- bookings

---

## Project Structure

```
src
│
├── dao
│   ├── UserDAO.java
│   ├── AdminDAO.java
│   ├── HotelDAO.java
│   ├── RoomDAO.java
│   └── BookingDAO.java
│
├── model
│   ├── User.java
│   ├── Admin.java
│   ├── Hotel.java
│   ├── Room.java
│   └── Booking.java
│
├── util
│   └── DBConnection.java
│
└── Main.java
```

---

## How to Run

1. Install MySQL.
2. Create the `hotel_booking` database.
3. Import the SQL tables.
4. Add the MySQL Connector/J JAR to the project.
5. Update the database username and password in `DBConnection.java`.
6. Run `Main.java`.

---

## Future Enhancements

- Password encryption (BCrypt)
- Online payment integration
- GUI using JavaFX
- Email notifications
- Room images
- Hotel reviews and ratings
- Search by price and star rating

---

## Author

** Thumu Vinaya Venkata Durga Nikhilesh

B.Tech – Computer Science and Engineering

---

## Learning Outcomes

This project demonstrates:

- Core Java
- Object-Oriented Programming
- JDBC Connectivity
- MySQL Database Operations
- DAO Design Pattern
- CRUD Operations
- Business Logic Implementation
- Exception Handling
- Console-Based Application Development