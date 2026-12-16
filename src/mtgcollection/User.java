// Samuel Stockstrom
package mtgcollection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class User {
    
    public static final int INVALID_USER_ID = -1;

    public static int currentUserId = INVALID_USER_ID;
    public static String currentUsername = "NA";

    private static int GetUserId(Connection conn, String username) {
        try {
            String sql = "SELECT user_id FROM app_user WHERE username = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet result = pstmt.executeQuery();
            if (result.next()) {
                int userId = result.getInt("user_id");
                currentUsername = username;
                return userId;
            }
            else {
                return INVALID_USER_ID;
            }
        }
        catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex.getMessage());
            return INVALID_USER_ID;
        }
    }

    static boolean CreateUser(Connection conn, String username, String password, String firstname, String lastname, String email) 
    {
        String sql = "INSERT INTO app_user (email, username, app_password, fname, lname) values (?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, email);
            pstmt.setString(2, username);
            pstmt.setString(3, password);
            pstmt.setString(4, firstname);
            pstmt.setString(5, lastname);
            
            int rowsAffected = pstmt.executeUpdate();
            
            boolean success = (rowsAffected == 1);
            
            if (success)
                currentUserId = GetUserId(conn, username);
            
            return success;

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
    }
    
    static boolean LoginUser(Connection conn, String username, String password) 
    {
        String sql = "SELECT app_password FROM app_user WHERE username = ?";
        
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, username);
            
            ResultSet result = pstmt.executeQuery();
            
            if (result.next()) {
                String correctPassword = result.getString("app_password");
                boolean isValid = (password.equals(correctPassword));
                if (isValid)
                    currentUserId = GetUserId(conn, username);
                return isValid;
            } else {
                System.out.println("User does not exist!");
                return false;
            }

        } catch (SQLException sqlex) {
            System.out.println("SQL Exception: " + sqlex.getMessage());
            return false;
        }
    }
}
