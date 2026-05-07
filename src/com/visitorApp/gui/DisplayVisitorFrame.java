package com.visitorApp.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.visitorApp.dao.VisitorDAO;
import com.visitorApp.model.Visitor;

import java.awt.*;
import java.util.List;

public class DisplayVisitorFrame extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;

    public DisplayVisitorFrame() {

        setTitle("All Visitors");
        setSize(600, 400);
        setLocationRelativeTo(null);

        initializeTable();
        loadVisitorData();
    }

    private void initializeTable() {

        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Timestamp");
        tableModel.addColumn("Name");
        tableModel.addColumn("Phone");
        tableModel.addColumn("Purpose");

        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void loadVisitorData() {

        List<Visitor> visitors =
            VisitorDAO.getAllVisitors();

        for(Visitor v : visitors) {

            tableModel.addRow(new Object[] {

                v.getId(),
                v.getTimestamp(),
                v.getName(),
                v.getPhone(),
                v.getPurpose()

            });

        }
    }
}