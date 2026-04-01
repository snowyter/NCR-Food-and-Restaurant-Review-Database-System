package com.ncrfoodreview.dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// DBConnection class provides a connection to the MySQL database
public class DBConnection {
    // MySQL database URL pointing to localhost on port 3306 with database name ccinfom_s19_04
    private static final String URL = "jdbc:mysql://localhost:3306/ccinfom_s19_04";
    
    // MySQL username (default is root)
    private static final String USER = "root";
    
    // MySQL password (default is admin)
    private static final String PASSWORD = "@Enr12ico2005";

    // Static method to get a connection to the database
    public static Connection getConnection() throws SQLException {
        // DriverManager.getConnection() establishes a connection to MySQL
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}