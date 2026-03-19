package com.ncrfoodreview.dao;

import com.ncrfoodreview.dbconnection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ReportDAO {

    public Map<String, Object> generateWebsiteTrafficReport(int month, int year) {
        Map<String, Object> report = new HashMap<>();
        
        // MySQL specific query using MONTH() and YEAR() functions
        String newUsersSql = "SELECT COUNT(*) AS count_new_users FROM USER WHERE MONTH(creation_date) = ? AND YEAR(creation_date) = ?";
        String activeUsersSql = "SELECT COUNT(DISTINCT user_id) AS count_active_users FROM USER";

        try (Connection conn = DBConnection.getConnection()) {
            
            // Calculate New Users
            try (PreparedStatement pstmtNew = conn.prepareStatement(newUsersSql)) {
                pstmtNew.setInt(1, month);
                pstmtNew.setInt(2, year);
                try (ResultSet rs = pstmtNew.executeQuery()) {
                    if (rs.next()) {
                        report.put("New Users", rs.getInt("count_new_users"));
                    } else {
                        report.put("New Users", 0);
                    }
                }
            }

            // Calculate Active Users
            try (PreparedStatement pstmtActive = conn.prepareStatement(activeUsersSql)) {
                try (ResultSet rs = pstmtActive.executeQuery()) {
                    if (rs.next()) {
                        report.put("Active Users", rs.getInt("count_active_users"));
                    } else {
                        report.put("Active Users", 0);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            report.put("Error", "Failed to generate report due to database error.");
        }

        return report;
    }
}
