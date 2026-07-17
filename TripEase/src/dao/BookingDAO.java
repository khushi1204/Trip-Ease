package dao;

import database.DBConnection;

import java.sql.*;

public class BookingDAO {

    // Book Ticket
    public void bookTicket(int userId, int busId) {

        String query = "INSERT INTO bookings(user_id,bus_id) VALUES(?,?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
        ) {

            ps.setInt(1, userId);
            ps.setInt(2, busId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nTicket Booked Successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Booking Failed!");
            e.printStackTrace();

        }

    }

    // Cancel Ticket
    public void cancelTicket(int bookingId) {

        String query = "DELETE FROM bookings WHERE booking_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
        ) {

            ps.setInt(1, bookingId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("\nBooking Cancelled Successfully!");

            } else {

                System.out.println("\nBooking ID Not Found.");

            }

        } catch (SQLException e) {

            System.out.println("Cancellation Failed!");
            e.printStackTrace();

        }

    }

    // View Booking History
    public void viewBookings(int userId) {

        String query =
                "SELECT booking_id,bus_id FROM bookings WHERE user_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n========== Booking History ==========\n");

            while (rs.next()) {

                found = true;

                System.out.println("Booking ID : "
                        + rs.getInt("booking_id"));

                System.out.println("Bus ID     : "
                        + rs.getInt("bus_id"));

                System.out.println("--------------------------------");

            }

            if (!found) {

                System.out.println("No Bookings Found.");

            }

        } catch (SQLException e) {

            System.out.println("Unable to Fetch Bookings!");
            e.printStackTrace();

        }

    }

}