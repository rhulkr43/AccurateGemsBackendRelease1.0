package com.stock;


import javax.swing.*;

import com.stock.Model.Product;

import java.awt.*;
import java.util.ArrayList;

public class DashboardFrame extends JFrame {

    private JPanel contentPanel;
    private ProductPanel productPanel;
    private ArrayList<Product> products;

    public DashboardFrame() {

        setTitle("Professional Stock Management");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Sample Data
        products = new ArrayList<>();
        products.add(new Product(1, "Laptop", 10, 50000));
        products.add(new Product(2, "Mouse", 50, 500));
        products.add(new Product(3, "Keyboard", 30, 1200));

        // Sidebar
        SidebarPanel sidebar = new SidebarPanel();
        add(sidebar, BorderLayout.WEST);

        // Header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(Color.WHITE);
        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Content Area
        contentPanel = new JPanel(new CardLayout());
        productPanel = new ProductPanel();
        productPanel.loadProducts(products);

        contentPanel.add(createDashboardCards(), "dashboard");
        contentPanel.add(productPanel, "products");

        add(contentPanel, BorderLayout.CENTER);

        // Navigation
        sidebar.btnDashboard.addActionListener(e -> switchPanel("dashboard"));
        sidebar.btnProducts.addActionListener(e -> switchPanel("products"));
    }

    private void switchPanel(String name) {
        CardLayout cl = (CardLayout) contentPanel.getLayout();
        cl.show(contentPanel, name);
    }

    private JPanel createDashboardCards() {

        JPanel panel = new JPanel(new GridLayout(1, 3, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 20, 20, 20));

        panel.add(createCard("Total Products", products.size()+"", new Color(46, 204, 113)));
        panel.add(createCard("Low Stock (<20)", countLowStock()+"", new Color(241, 196, 15)));
        panel.add(createCard("Total Inventory Value", "₹ " + calculateTotalValue(), new Color(231, 76, 60)));

        return panel;
    }

    private JPanel createCard(String title, String value, Color color) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel lblValue = new JLabel(value);
        lblValue.setForeground(Color.WHITE);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 26));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        return card;
    }

    private int countLowStock() {
        int count = 0;
        for (Product p : products) {
            if (p.getQuantity() < 20) count++;
        }
        return count;
    }

    private double calculateTotalValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getTotalValue();
        }
        return total;
    }
}
