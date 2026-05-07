package com.visitorApp.gui;

import javax.swing.*;
import java.awt.*;

import com.visitorApp.dao.VisitorDAO;
import com.visitorApp.model.Visitor;

public class DeleteVisitorFrame extends JFrame {

    private JTextField idField;
    private JButton loadButton;
    private JButton deleteButton;

    private JLabel nameLabel;
    private JLabel phoneLabel;
    private JLabel purposeLabel;

    public DeleteVisitorFrame() {

        setTitle("Delete Visitor");
        setSize(400, 300);
        setLocationRelativeTo(null);

        initializeComponents();
        setupLayout();
        setupActions();
    }

    private void initializeComponents() {

        idField = new JTextField();

        loadButton = new JButton("Load");
        deleteButton = new JButton("Delete");

        nameLabel = new JLabel("-");
        phoneLabel = new JLabel("-");
        purposeLabel = new JLabel("-");
    }

    private void setupLayout() {

        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Visitor ID:"));
        add(idField);

        add(loadButton);
        add(new JLabel());

        add(new JLabel("Name:"));
        add(nameLabel);

        add(new JLabel("Phone:"));
        add(phoneLabel);

        add(new JLabel("Purpose:"));
        add(purposeLabel);

        add(deleteButton);
    }

    private void setupActions() {

        loadButton.addActionListener(e -> loadVisitor());

        deleteButton.addActionListener(e -> deleteVisitor());
    }

    private void loadVisitor() {

        try {

            int id =
                Integer.parseInt(idField.getText().trim());

            Visitor visitor =
                VisitorDAO.getVisitorById(id);

            if(visitor == null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Visitor not found."
                );

                return;
            }

            nameLabel.setText(visitor.getName());
            phoneLabel.setText(visitor.getPhone());
            purposeLabel.setText(visitor.getPurpose());

        }
        catch(Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid ID."
            );
        }
    }

    private void deleteVisitor() {

        try {

            int id =
                Integer.parseInt(idField.getText().trim());

            int confirm =
                JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this visitor?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
                );

            if(confirm != JOptionPane.YES_OPTION)
                return;

            boolean success =
                VisitorDAO.deleteVisitor(id);

            if(success) {

                JOptionPane.showMessageDialog(
                    this,
                    "Visitor deleted successfully."
                );

                dispose();
            }
            else {

                JOptionPane.showMessageDialog(
                    this,
                    "Delete failed."
                );
            }
        }
        catch(Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid ID."
            );
        }
    }
}