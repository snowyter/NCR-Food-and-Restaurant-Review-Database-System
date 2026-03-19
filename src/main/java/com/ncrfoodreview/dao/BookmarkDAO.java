package com.ncrfoodreview.dao;

import com.ncrfoodreview.dbconnection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookmarkDAO {

    public boolean addBookmark(String userId, String restaurantId) {
        String checkUserSql = "SELECT user_id FROM USER WHERE user_id = ?";
        String insertBookmarkSql = "INSERT INTO USER_FAVORITE (user_id, restaurant_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            
            // First, verify if the user exists
            try (PreparedStatement checkUserStmt = conn.prepareStatement(checkUserSql)) {
                checkUserStmt.setString(1, userId);
                try (ResultSet rs = checkUserStmt.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("User does not exist. Bookmark cannot be added.");
                        return false; // User not found
                    }
                }
            }

            // User exists, insert the bookmark
            try (PreparedStatement insertStmt = conn.prepareStatement(insertBookmarkSql)) {
                insertStmt.setString(1, userId);
                insertStmt.setString(2, restaurantId);
                
                int rowsAffected = insertStmt.executeUpdate();
                return rowsAffected > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
