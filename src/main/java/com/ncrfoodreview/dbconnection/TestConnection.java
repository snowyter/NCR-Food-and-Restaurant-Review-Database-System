package com.ncrfoodreview.dbconnection;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        try {
            // Try to get a connection
            Connection conn = DBConnection.getConnection();
            
            if (conn != null) {
                System.out.println("✓ Successfully connected to database!");
                System.out.println("Database: ccinfom_s19_04");
                conn.close();
            } else {
                System.out.println("✗ Connection failed!");
            }
        } catch (SQLException e) {
            System.out.println("✗ Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}