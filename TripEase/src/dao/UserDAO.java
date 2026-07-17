package dao;

import database.DBConnection;

import java.sql.*;

public class UserDAO {

    public boolean registerUser(
            String name,
            String email,
            String password
    ) {

        String query =
                "INSERT INTO users(name,email,password) VALUES(?,?,?)";

        try (

                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query);

        ) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Registration Successful!");
                return true;

            }

        }

        catch (SQLIntegrityConstraintViolationException e) {

            System.out.println("Email already exists.");

        }

        catch (SQLException e) {

            System.out.println("Registration Failed.");
            e.printStackTrace();

        }

        return false;

    }
    public int loginUser(
            String email,
            String password
    ) {

        String query =
                "SELECT user_id FROM users WHERE email=? AND password=?";

        try (

                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query);

        ) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Login Successful!");
                return rs.getInt("user_id");

            }

        } catch (SQLException e) {

            System.out.println("Login Failed.");
            e.printStackTrace();

        }

        System.out.println("Invalid Email or Password.");
        return -1;

    }

}