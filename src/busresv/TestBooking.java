package busresv;

import java.sql.SQLException;

public class TestBooking {
    public static void main(String[] args) {
        try {
            // Step 1: Create Booking object (user will enter details)
            Booking booking = new Booking();

            // Step 2: Check availability
            if (booking.isAvailable()) {
                BookingDAO bookingDAO = new BookingDAO();
                
                // Step 3: Add booking to database
                bookingDAO.addBooking(booking);
                System.out.println("Booking confirmed for " + booking.passengerName);
            } else {
                System.out.println("Sorry, bus is full. Booking not possible.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
