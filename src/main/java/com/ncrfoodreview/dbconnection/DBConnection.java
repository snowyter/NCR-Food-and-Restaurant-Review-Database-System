package com.ncrfoodreview.dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/ccinfom_s19_04"; // just replace schema name if you
                                                                                    // have your own
    private static final String USER = "root";
    private static final String PASSWORD = "admin"; // just replace with your own password if you want to test

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
