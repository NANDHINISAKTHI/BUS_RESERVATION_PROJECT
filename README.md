BUS RESERVATION PROJECT STRUCTURE

BUSRESERVATION/
 ├── src/busresv/        # Java source code
 │   ├── Booking.java
 │   ├── BookingDAO.java
 │   ├── Bus.java
 │   ├── BusDAO.java
 │   ├── BusDemo.java        # Main entry point
 │   ├── DbConnection.java   # Database connection setup
 │   └── TestBooking.java
 ├── bin/               # Compiled .class files
 ├── lib/               # JDBC driver (mysql-connector-j-8.0.31.jar)
 ├── .classpath         # Eclipse classpath config
 ├── .project           # Eclipse project config
 └── .settings/         # Eclipse settings

⚙️ Technologies Used

    Java (JDK 8 or later)
    JDBC API
    MySQL Database
    Eclipse IDE (for development)


CONFIGURE MYSQL DATABASE

CREATE DATABASE busreservation;

USE busreservation;

CREATE TABLE bus (
    id INT PRIMARY KEY,
    ac BOOLEAN,
    capacity INT
);

CREATE TABLE booking (
    id INT PRIMARY KEY AUTO_INCREMENT,
    passenger_name VARCHAR(100),
    bus_id INT,
    travel_date DATE,
    FOREIGN KEY (bus_id) REFERENCES bus(id)
);

🚀 How to Run

    Import the project into Eclipse.

    Add MySQL JDBC Driver (lib/mysql-connector-j-8.0.31.jar) to build path.

    Update DbConnection.java with your DB username & password.

    Run BusDemo.java → Follow console instructions.

📖 Features

    View bus details & availability

    Book tickets for passengers

    Store data in MySQL database


