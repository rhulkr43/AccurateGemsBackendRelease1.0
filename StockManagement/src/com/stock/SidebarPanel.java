package com.stock;

import javax.swing.*;
import java.awt.*;

public class SidebarPanel extends JPanel {

    public JButton btnDashboard = new JButton("Dashboard");
    public JButton btnProducts = new JButton("Products");
    public JButton btnReports = new JButton("Reports");
    public JButton btnLogout = new JButton("Logout");

    public SidebarPanel() {

        setBackground(new Color(30, 39, 46));
        setLayout(new GridLayout(6, 1, 10, 15));
        setPreferredSize(new Dimension(220, 600));

        JButton[] buttons = {btnDashboard, btnProducts, btnReports, btnLogout};

        for (JButton btn : buttons) {
            btn.setFocusPainted(false);
            btn.setBackground(new Color(52, 73, 94));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
            add(btn);
        }
    }
}
