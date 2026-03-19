package com.ncrfoodreview.view;

import com.ncrfoodreview.controller.ReportController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class ReportWindow extends JFrame {
    private JTextField txtMonth, txtYear;
    private JButton btnGenerate, btnBack;
    private JTextArea txtReportArea;
    private ReportController controller;

    public ReportWindow() {
        controller = new ReportController();
        setTitle("Website Traffic Report");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Month (1-12):"));
        txtMonth = new JTextField();
        inputPanel.add(txtMonth);

        inputPanel.add(new JLabel("Year (e.g., 2026):"));
        txtYear = new JTextField();
        inputPanel.add(txtYear);

        add(inputPanel, BorderLayout.NORTH);

        txtReportArea = new JTextArea();
        txtReportArea.setEditable(false);
        txtReportArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(new JScrollPane(txtReportArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnGenerate = new JButton("Generate Traffic Report");
        btnBack = new JButton("Back");

        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnBack);

        add(buttonPanel, BorderLayout.SOUTH);

        btnGenerate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int month = Integer.parseInt(txtMonth.getText());
                    int year = Integer.parseInt(txtYear.getText());

                    Map<String, Object> report = controller.generateWebsiteTrafficReport(month, year);
                    
                    if (report.containsKey("Error")) {
                        txtReportArea.setText((String) report.get("Error"));
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Website Traffic Report for ").append(month).append("/").append(year).append("\n\n");
                        sb.append("Total New Users: ").append(report.get("New Users")).append("\n");
                        sb.append("Total Active Users: ").append(report.get("Active Users")).append("\n");
                        txtReportArea.setText(sb.toString());
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ReportWindow.this, "Please enter valid numeric values for Month and Year.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        setLocationRelativeTo(null);
    }
}
