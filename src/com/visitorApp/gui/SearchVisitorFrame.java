package com.visitorApp.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import com.visitorApp.dao.VisitorDAO;
import com.visitorApp.model.Visitor;

import java.util.List;

public class SearchVisitorFrame extends JFrame {

    private JComboBox<String> fieldCombo;
    private JTextField searchField;
    private JButton searchButton;

    private JTable table;
    private DefaultTableModel tableModel;

    public SearchVisitorFrame() {

        setTitle("Search Visitor");
        setSize(700, 400);
        setLocationRelativeTo(null);

        initializeComponents();
        buildLayout();
        setupActions();
    }

    private void initializeComponents() {

        fieldCombo =
            new JComboBox<>(new String[]{
                "id",
                "name",
                "phone",
                "purpose"
            });

        searchField = new JTextField();

        searchButton = new JButton("Search");

        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Timestamp");
        tableModel.addColumn("Name");
        tableModel.addColumn("Phone");
        tableModel.addColumn("Purpose");

        table = new JTable(tableModel);
    }

    private void buildLayout() {

        JPanel topPanel = new JPanel(new BorderLayout(10,10));

        topPanel.add(fieldCombo, BorderLayout.WEST);
        topPanel.add(searchField, BorderLayout.CENTER);
        topPanel.add(searchButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void setupActions() {

        searchButton.addActionListener(e -> performSearch());
    }

    private void performSearch() {

        String field =
            fieldCombo.getSelectedItem().toString();

        String value =
            searchField.getText().trim();

        if(value.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Enter search value."
            );

            return;
        }

        tableModel.setRowCount(0);

        List<Visitor> list =
            VisitorDAO.searchVisitors(field, value);

        if(list.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No matching visitor found."
            );

            return;
        }

        for(Visitor v : list) {

            tableModel.addRow(new Object[]{
                v.getId(),
                v.getTimestamp(),
                v.getName(),
                v.getPhone(),
                v.getPurpose()
            });
        }
    }
}