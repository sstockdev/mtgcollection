// Rivers Martin
package mtgcollection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Deck {

    static boolean create(Connection conn, String deckName, String deckDesc, String deckFormat) {
        if (User.currentUserId == User.INVALID_USER_ID) {
            System.out.println("You must sign in first!");
            return false;
        }

        String sql = "INSERT INTO deck (user_id, deck_name, deck_desc, deck_format) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, User.currentUserId);
            pstmt.setString(2, deckName);
            pstmt.setString(3, deckDesc);
            pstmt.setString(4, deckFormat);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected == 1;

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
    }

    static boolean remove(Connection conn, int deckId) {
        if (User.currentUserId == User.INVALID_USER_ID) {
            System.out.println("You must sign in first!");
            return false;
        }

        String clearCardsSql = "UPDATE card SET deck_id = NULL WHERE deck_id = ? AND user_id = ?";
        String deleteDeckSql = "DELETE FROM deck WHERE deck_id = ? AND user_id = ?";

        try {
            PreparedStatement pstmt1 = conn.prepareStatement(clearCardsSql);
            pstmt1.setInt(1, deckId);
            pstmt1.setInt(2, User.currentUserId);
            pstmt1.executeUpdate();

            PreparedStatement pstmt2 = conn.prepareStatement(deleteDeckSql);
            pstmt2.setInt(1, deckId);
            pstmt2.setInt(2, User.currentUserId);

            int rowsAffected = pstmt2.executeUpdate();
            return rowsAffected == 1;

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
    }

    static boolean addCard(Connection conn, int deckId, int cardId) {
        if (User.currentUserId == User.INVALID_USER_ID) {
            System.out.println("You must sign in first!");
            return false;
        }

        String sql = "UPDATE card SET deck_id = ? WHERE card_id = ? AND user_id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, deckId);
            pstmt.setInt(2, cardId);
            pstmt.setInt(3, User.currentUserId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected == 1;

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
    }

    // Matches Card.viewCards format: "Card ID | Card Name | Card Set | Rarity | Artist | Card Value"
    static ArrayList<String> cards(Connection conn, int deckId) {
        ArrayList<String> deckCards = new ArrayList<>();
        String sql = "SELECT * FROM card WHERE deck_id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, deckId);

            ResultSet result = pstmt.executeQuery();

            while (result.next()) {
                deckCards.add(
                    result.getInt("card_id") + " | " +
                    result.getString("card_name") + " | " +
                    result.getString("card_set") + " | " +
                    result.getString("rarity") + " | " +
                    result.getString("artist") + " | " +
                    result.getInt("card_value")
                );
            }

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
        }

        return deckCards;
    }
}
