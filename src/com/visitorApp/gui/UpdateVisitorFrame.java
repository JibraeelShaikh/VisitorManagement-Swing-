package com.visitorApp.gui;

import javax.swing.*;
import java.awt.*;

import com.visitorApp.dao.VisitorDAO;
import com.visitorApp.model.Visitor;

public class UpdateVisitorFrame extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField purposeField;

    private JButton loadButton;
    private JButton updateButton;

    public UpdateVisitorFrame() {

        setTitle("Update Visitor");
        setSize(400, 300);
        setLocationRelativeTo(null);

        initializeComponents();
        setupLayout();
        setupActions();
    }

    private void initializeComponents() {

        idField = new JTextField();

        nameField = new JTextField();
        phoneField = new JTextField();
        purposeField = new JTextField();

        loadButton = new JButton("Load");
        updateButton = new JButton("Update");
    }

    private void setupLayout() {

        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Visitor ID:"));
        add(idField);

        add(loadButton);
        add(new JLabel());

        add(new JLabel("Name:"));
        add(nameField);

        add(new JLabel("Phone:"));
        add(phoneField);

        add(new JLabel("Purpose:"));
        add(purposeField);

        add(updateButton);
    }

    private void setupActions() {

        loadButton.addActionListener(e -> loadVisitor());

        updateButton.addActionListener(e -> updateVisitor());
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

            nameField.setText(visitor.getName());
            phoneField.setText(visitor.getPhone());
            purposeField.setText(visitor.getPurpose());

        }
        catch(Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid ID."
            );
        }
    }

    private void updateVisitor() {

        try {

            int id =
                Integer.parseInt(idField.getText().trim());

            String name =
                nameField.getText().trim();

            String phone =
                phoneField.getText().trim();

            String purpose =
                purposeField.getText().trim();

            boolean success =
                VisitorDAO.updateVisitor(id, name, phone, purpose);

            if(success) {

                JOptionPane.showMessageDialog(
                    this,
                    "Visitor updated successfully."
                );

                dispose();
            }
            else {

                JOptionPane.showMessageDialog(
                    this,
                    "Update failed."
                );
            }
        }
        catch(Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid data."
            );
        }
    }
}