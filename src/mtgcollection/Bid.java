// Samuel Stockstrom
package mtgcollection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class Bid {

    static boolean CreateBid(Connection conn, int listing_id, double bid_offer) 
    {
        String sql = "INSERT INTO bids (user_id, listing_id, bid_offer) values (?, ?, ?)";
        
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setInt(1, User.currentUserId);
            pstmt.setInt(2, listing_id);
            pstmt.setDouble(3, bid_offer);
            
            int rowsAffected = pstmt.executeUpdate();
            
            return (rowsAffected == 1);

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
    }
    
    public static ArrayList<String> viewBids(Connection conn, int listing_id)
    {
        String sql = "SELECT user_id, bid_offer FROM bids WHERE listing_id = ?";
        ArrayList<String> Bids = new ArrayList<>();

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, listing_id);
            ResultSet result = pstmt.executeQuery();

            while (result.next())
                Bids.add(result.getInt("user_id") + " | " + result.getBigDecimal("bid_offer").toPlainString());

            return Bids;

        } catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex.getMessage());
            return new ArrayList<>();
        }
    }
}
