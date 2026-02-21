package com.stock;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.stock.Model.Product;

import java.awt.*;
import java.util.ArrayList;

public class ProductPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;

    public ProductPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Name", "Qty", "Price", "Total"});

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);
    }

    public void loadProducts(ArrayList<Product> products) {
        model.setRowCount(0);
        for (Product p : products) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getQuantity(),
                    p.getPrice(),
                    p.getTotalValue()
            });
        }
    }
}
