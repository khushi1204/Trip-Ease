package dao;

import database.DBConnection;

import java.sql.*;

public class BusDAO {

    // Add a New Bus
    public void addBus(String busName, String source,
                       String destination, Time departureTime,
                       int price) {

        String query = "INSERT INTO buses(bus_name, source, destination, departure_time, price) VALUES(?,?,?,?,?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
        ) {

            ps.setString(1, busName);
            ps.setString(2, source);
            ps.setString(3, destination);
            ps.setTime(4, departureTime);
            ps.setInt(5, price);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nBus Added Successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to Add Bus!");
            e.printStackTrace();

        }
    }

    // View All Buses
    public void viewAllBuses() {

        String query = "SELECT * FROM buses";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();
        ) {

            System.out.println("\n================ Available Buses ================\n");

            while (rs.next()) {

                System.out.println("Bus ID          : " + rs.getInt("bus_id"));
                System.out.println("Bus Name        : " + rs.getString("bus_name"));
                System.out.println("Source          : " + rs.getString("source"));
                System.out.println("Destination     : " + rs.getString("destination"));
                System.out.println("Departure Time  : " + rs.getTime("departure_time"));
                System.out.println("Price           : ₹" + rs.getInt("price"));
                System.out.println("----------------------------------------------");
            }

        } catch (SQLException e) {

            System.out.println("Unable to Fetch Bus Details!");
            e.printStackTrace();

        }

    }

    // Search Bus
    public void searchBus(String source, String destination) {

        String query = "SELECT * FROM buses WHERE source=? AND destination=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
        ) {

            ps.setString(1, source);
            ps.setString(2, destination);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nBus ID          : " + rs.getInt("bus_id"));
                System.out.println("Bus Name        : " + rs.getString("bus_name"));
                System.out.println("Departure Time  : " + rs.getTime("departure_time"));
                System.out.println("Price           : ₹" + rs.getInt("price"));
                System.out.println("-----------------------------------------");

            }

            if (!found) {

                System.out.println("\nNo Bus Available.");

            }

        } catch (SQLException e) {

            System.out.println("Search Failed!");
            e.printStackTrace();

        }

    }

}