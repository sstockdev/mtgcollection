package mtgcollection;

import java.sql.*;
import java.util.Scanner;

public class Main {

    static String jdbcURL = "jdbc:postgresql://localhost:5432/collection_app";
    static String username = "postgres";
    static String password = "1234";

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(jdbcURL, username, password);

            Scanner scanner = new Scanner(System.in);
            int choice = 0;

            do {
                System.out.println("\n### MTG Collection ###");

                if (!User.currentUserId.equals("invalid")) {
                    System.out.println("Signed in as " + User.currentUsername);
                } else {
                    System.out.println("1. Sign in");
                    System.out.println("2. Sign up");
                }

                System.out.println("3. View Collection");
                System.out.println("4. Exit");
                System.out.println("Option: ");

                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                } else {
                    System.out.println("Invalid option.");
                    scanner.nextLine();
                    continue;
                }

                switch (choice) {
                    case 1:
                        System.out.print("Username: ");
                        String loginUsername = scanner.nextLine();
                        System.out.print("Password: ");
                        String loginPassword = scanner.nextLine();

                        boolean loginSuccess = User.LoginUser(conn, loginUsername, loginPassword);

                        if (loginSuccess) {
                            System.out.println("Logged in!");
                        } else {
                            System.out.println("Could not log in...");
                        }

                        break;
                    case 2:
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Username: ");
                        String username = scanner.nextLine();
                        System.out.print("Password: ");
                        String password = scanner.nextLine();
                        System.out.print("First Name: ");
                        String firstname = scanner.nextLine();
                        System.out.print("Last Name: ");
                        String lastname = scanner.nextLine();

                        boolean registerSuccess = User.CreateUser(conn, username, password, firstname, lastname, email);

                        if (registerSuccess) {
                            System.out.println("Registered successfully!");
                        } else {
                            System.out.println("Registration failed!");
                        }

                        break;
                    case 3:
                        ViewCollectionMenu(conn);
                        break;
                    case 4:
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } while (choice != 4);

            scanner.close();

        } catch (ClassNotFoundException ex) {
            System.out.println("Cannot load driver");
        } catch (SQLException sqlex) {
            System.out.println("Could not connect to server");
        }
    }

    private static void ViewCollectionMenu(Connection conn) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n### MTG Collection ###");

            if (!User.currentUserId.equals("invalid")) {
                System.out.println("Signed in as " + User.currentUsername);
            } else
                return;

            // display collection here
            System.out.println("### TABLE ###");
            
            for(String card : Card.viewCards(conn, User.currentUserId))
                System.out.println(card);
            
            System.out.println("1. Add Card   2. Remove Card   3. Exit");
            System.out.println("Option: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Invalid option.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Username: ");
                        String username = scanner.nextLine();
                        System.out.print("Password: ");
                        String password = scanner.nextLine();
                        System.out.print("First Name: ");
                        String firstname = scanner.nextLine();
                        System.out.print("Last Name: ");
                        String lastname = scanner.nextLine();

                        boolean registerSuccess = User.CreateUser(conn, username, password, firstname, lastname, email);

                        if (registerSuccess) {
                            System.out.println("Registered successfully!");
                        } else {
                            System.out.println("Registration failed!");
                        }
                    break;
                case 2:
                    
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 3);
    }
}
