// Nathanael Hadgu
package mtgcollection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.ResultSet;

public class Card {
     static boolean CreateCard(Connection conn, String userid, int deck_id, String cardName, String set, String rarity, String artist, int value) 
    {
        String sql = "INSERT INTO card (user_id, deck_id, card_name, card_set, rarity, artist, card_value, entered_timestamp) values (?,?,?,?,?,?,?,?,?)";
  
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            if(userid.equals("N/A")){
                return false;
            }
            else{
                pstmt.setString(1, cardName);
                pstmt.setString(2, set);
                pstmt.setString(3, rarity);
                pstmt.setString(4, artist);
                pstmt.setInt(5, value);

                int rowsAffected = pstmt.executeUpdate();

                boolean success = (rowsAffected == 1);

                return success;
            }
        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
        
        
    }
     
     static boolean deleteCard(Connection conn, String cardid)
     {
         String sql = "DELETE FROM card WHERE card_id = ?";
         
         try{
             PreparedStatement pstmt = conn.prepareStatement(sql);
             pstmt.setString(1,cardid);
             
            return pstmt.executeUpdate()==1; 
         }
         catch (SQLException ex) {
             System.out.println("SQL Exception: " + ex.getMessage());
             return false;
         }
         
     }
     
     // getUserCards -> String[] which is a list of "Card Name | Card Set | Rarity | Artist | Card Value" for every user's card
     static ArrayList<String> viewCards (Connection conn, String userid)
     {
         String sql = "SELECT * FROM card WHERE user_id = ?";
         ArrayList<String> Cards = new ArrayList<>();
         
         try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(userid));
            ResultSet result = pstmt.executeQuery();
    
            while(result.next())
                Cards.add(result.getString("card_name") + " |" + result.getString("card_set") + " | "+result.getString("rarity")+" | "+result.getString("artist")+" | "+result.getInt("value"));
            
            return Cards;
         }
         catch (SQLException ex) {
             System.out.println("SQL Exception: " + ex.getMessage());
             ex.printStackTrace();
             return new ArrayList<>();
         }
     }
}
