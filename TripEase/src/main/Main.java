package main;

import dao.BookingDAO;
import dao.BusDAO;
import dao.UserDAO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        BusDAO busDAO = new BusDAO();
        BookingDAO bookingDAO = new BookingDAO();

        while (true) {

            System.out.println("\n======================================");
            System.out.println("     TRIPEASE BUS BOOKING SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    userDAO.registerUser(name, email, password);
                    break;

                case 2:

                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPassword = sc.nextLine();

                    int userId = userDAO.loginUser(loginEmail, loginPassword);

                    if (userId != -1) {

                        boolean logout = false;

                        while (!logout) {

                            System.out.println("\n======================================");
                            System.out.println("            USER MENU");
                            System.out.println("======================================");
                            System.out.println("1. View All Buses");
                            System.out.println("2. Search Bus");
                            System.out.println("3. Book Ticket");
                            System.out.println("4. View My Bookings");
                            System.out.println("5. Cancel Booking");
                            System.out.println("6. Logout");
                            System.out.print("Enter your choice: ");

                            int userChoice = sc.nextInt();
                            sc.nextLine();

                            switch (userChoice) {

                                case 1:

                                    busDAO.viewAllBuses();
                                    break;

                                case 2:

                                    System.out.print("Enter Source: ");
                                    String source = sc.nextLine();

                                    System.out.print("Enter Destination: ");
                                    String destination = sc.nextLine();

                                    busDAO.searchBus(source, destination);
                                    break;

                                case 3:

                                    System.out.print("Enter Bus ID: ");
                                    int busId = sc.nextInt();

                                    bookingDAO.bookTicket(userId, busId);
                                    break;

                                case 4:

                                    bookingDAO.viewBookings(userId);
                                    break;

                                case 5:

                                    System.out.print("Enter Booking ID: ");
                                    int bookingId = sc.nextInt();

                                    bookingDAO.cancelTicket(bookingId);
                                    break;

                                case 6:

                                    logout = true;
                                    System.out.println("\nLogged Out Successfully!");
                                    break;

                                default:

                                    System.out.println("Invalid Choice!");

                            }

                        }

                    }

                    break;

                case 3:

                    System.out.println("\nThank You for Using TripEase!");
                    System.out.println("Visit Again.");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}