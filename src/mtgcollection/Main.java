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

                if (User.currentUserId != User.INVALID_USER_ID) {
                    System.out.println("Signed in as " + User.currentUsername);
                } else {
                    System.out.println("1. Sign in");
                    System.out.println("2. Sign up");
                }

                System.out.println("3. View Collection");
                System.out.println("4. Create Deck");
                System.out.println("5. Remove Deck");
                System.out.println("6. Add Card to Deck");
                System.out.println("7. View Deck Cards");
                System.out.println("8. Exit");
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
                        System.out.print("Deck Name: ");
                        String deckName = scanner.nextLine();
                        System.out.print("Deck Description: ");
                        String deckDesc = scanner.nextLine();
                        System.out.print("Deck Format: ");
                        String deckFormat = scanner.nextLine();

                        boolean createSuccess = Deck.create(conn, deckName, deckDesc, deckFormat);

                        if (createSuccess) {
                            System.out.println("Deck created!");
                        } else {
                            System.out.println("Could not create deck...");
                        }
                        break;
                    case 5:
                        System.out.print("Deck ID to remove: ");
                        int removeDeckId = scanner.nextInt();
                        scanner.nextLine();

                        boolean removeSuccess = Deck.remove(conn, removeDeckId);

                        if (removeSuccess) {
                            System.out.println("Deck removed!");
                        } else {
                            System.out.println("Could not remove deck...");
                        }

                        break;
                    case 6:
                        System.out.print("Deck ID: ");
                        int deckId = scanner.nextInt();
                        System.out.print("Card ID: ");
                        int cardId = scanner.nextInt();
                        scanner.nextLine();

                        boolean addSuccess = Deck.addCard(conn, deckId, cardId);

                        if (addSuccess) {
                            System.out.println("Card added to deck!");
                        } else {
                            System.out.println("Could not add card...");
                        }

                        break;
                    case 7:
                        System.out.print("Deck ID: ");
                        int viewDeckId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("### DECK CARDS ###");
                        for (String card : Deck.cards(conn, viewDeckId)) {
                            System.out.println(card);
                        }
                        break;
                    case 8:
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } while (choice != 8);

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

            if (User.currentUserId != User.INVALID_USER_ID) {
                System.out.println("Signed in as " + User.currentUsername);
            } else
                return;

            // display collection here
            System.out.println("### TABLE ###");

            for (String card : Card.viewCards(conn, User.currentUserId))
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
                    System.out.print("Card name: ");
                    String name = scanner.nextLine();
                    System.out.print("Card Set: ");
                    String set = scanner.nextLine();
                    System.out.print("Card Rarity: ");
                    String rarity = scanner.nextLine();
                    System.out.print("Card Artist: ");
                    String artist = scanner.nextLine();
                    System.out.print("Card Value: ");
                    int value;
                    try {
                        value = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException ex) {
                        System.out.println("Card value must be a whole number.");
                        break;
                    }

                    boolean addSuccess = Card.CreateCard(conn, User.currentUserId, -1, name, set, rarity, artist, value);

                    if (addSuccess) {
                        System.out.println("Card added!");
                    } else {
                        System.out.println("Could not add card.");
                    }

                    break;
                case 2:
                    System.out.println("Enter the ID of the card to remove:");
                    String cardid = scanner.nextLine();

                    if (Card.deleteCard(conn, User.currentUserId, cardid)) {
                        System.out.println("Card removed");
                    } else {
                        System.out.println("Card does not exist");
                    }
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 3);
    }
}
