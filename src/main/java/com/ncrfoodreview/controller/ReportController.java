package com.ncrfoodreview.controller;

import com.ncrfoodreview.dao.ReportDAO;

import java.util.Map;

public class ReportController {
    private ReportDAO reportDAO;

    public ReportController() {
        this.reportDAO = new ReportDAO();
    }

    public Map<String, Object> generateWebsiteTrafficReport(int month, int year) {
        return reportDAO.generateWebsiteTrafficReport(month, year);
    }
}
