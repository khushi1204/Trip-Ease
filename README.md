# 🚌 TripEase - Bus Management System

TripEase is a Java-based Bus Management System developed to simplify the bus ticket booking process. The system allows users to search buses, book tickets, manage reservations, and enables administrators to manage buses, routes, and schedules efficiently.

---

## 🚀 Features

### User
- User Registration & Login
- Search Available Buses
- Book Bus Tickets
- View Booking Details
- Cancel Bookings

### Admin
- Admin Login
- Add New Buses
- Update Bus Details
- Delete Bus Records
- Manage Routes & Schedules

---

## 🛠️ Tech Stack

- Java
- JDBC
- MySQL
- HTML
- CSS
- JavaScript

---

## 📂 Project Structure

```
TripEase
│── src/
│   ├── dao/
│   ├── database/
│   ├── model/
│   ├── ui/
│   └── Main.java
│
├── frontend/
├── database/
│   └── tripease.sql
│
├── README.md
└── .gitignore
```

---

## 🗄️ Database Setup

1. Install MySQL.
2. Create a new database.
3. Import the `database/tripease.sql` file.
4. Update the database credentials in `DBConnection.java`.

---

## ▶️ How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Import the MySQL database.
4. Update database username and password.
5. Run the `Main.java` file.

---

## 📸 Screenshots

Add screenshots of:

- Login Page
- Registration Page
- Home Page
- Bus Booking Page
- Booking Confirmation

Store them inside a `screenshots/` folder and reference them here.

Example:

```markdown
![Login](screenshots/login.png)
```

---

## 💡 Future Enhancements

- Online Payment Integration
- Email Ticket Confirmation
- Seat Selection
- Bus Tracking using GPS
- Mobile Responsive UI

---

## 👩‍💻 Author

**Khushi Kumari**

B.Tech - Computer Science & Engineering

---

## ⭐ Project Highlights

- Developed using Java and JDBC.
- Implemented CRUD operations for bus and booking management.
- Designed a relational MySQL database for efficient data storage.
- Improved booking accuracy by maintaining real-time seat availability.
- Built a simple and user-friendly interface using HTML, CSS, and JavaScript.