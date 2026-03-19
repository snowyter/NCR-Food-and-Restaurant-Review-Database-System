package com.ncrfoodreview;

import com.ncrfoodreview.view.MainDashboard;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MainDashboard dashboard = new MainDashboard();
                dashboard.setVisible(true);
            }
        });
    }
}
