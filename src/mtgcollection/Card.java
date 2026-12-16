// Nathanael Hadgu
package mtgcollection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.sql.ResultSet;

public class Card {

    static boolean CreateCard(Connection conn, int userid, int deck_id, String cardName, String set, String rarity, String artist, int value)
    {
        if (userid == User.INVALID_USER_ID) {
            return false;
        }

        String sql = "INSERT INTO card (user_id, deck_id, card_name, card_set, rarity, artist, card_value) values (?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, userid);
            if (deck_id < 0) {
                pstmt.setNull(2, Types.INTEGER);
            } else {
                pstmt.setInt(2, deck_id);
            }
            pstmt.setString(3, cardName);
            pstmt.setString(4, set);
            pstmt.setString(5, rarity);
            pstmt.setString(6, artist);
            pstmt.setInt(7, value);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected == 1;

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
    }

    static boolean deleteCard(Connection conn, int userid, String cardid)
    {
        int parsedCardId;
        try {
            parsedCardId = Integer.parseInt(cardid.trim());
        } catch (NumberFormatException ex) {
            return false;
        }

        String sql = "DELETE FROM card WHERE card_id = ? AND user_id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, parsedCardId);
            pstmt.setInt(2, userid);

            return pstmt.executeUpdate() == 1;

        } catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex.getMessage());
            return false;
        }
    }

    // getUserCards -> String[] which is a list of "Card ID | Card Name | Card Set | Rarity | Artist | Card Value" for every user's card
    public static ArrayList<String> viewCards(Connection conn, int userid)
    {
        String sql = "SELECT * FROM card WHERE user_id = ?";
        ArrayList<String> Cards = new ArrayList<>();

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userid);
            ResultSet result = pstmt.executeQuery();

            while (result.next())
                Cards.add(result.getInt("card_id") + " | " + result.getString("card_name") + " | " + result.getString("card_set") + " | " + result.getString("rarity") + " | " + result.getString("artist") + " | " + result.getInt("card_value"));

            return Cards;

        } catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex.getMessage());
            ex.printStackTrace();
            return new ArrayList<>();
        }
    }
}
