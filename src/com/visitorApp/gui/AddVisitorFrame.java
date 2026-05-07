package com.visitorApp.gui;

import javax.swing.*;
import java.awt.*;

import com.visitorApp.dao.VisitorDAO;

public class AddVisitorFrame extends JFrame {

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField purposeField;

    private JButton saveButton;
    private JButton cancelButton;

    public AddVisitorFrame() {

        setTitle("Add Visitor");
        setSize(400, 300);
        setLocationRelativeTo(null);

        initializeComponents();
        setupLayout();
        setupActions();
    }

    private void initializeComponents() {

        nameField = new JTextField();
        phoneField = new JTextField();
        purposeField = new JTextField();

        saveButton = new JButton("Save");
        cancelButton = new JButton("Cancel");
    }

    private void setupLayout() {

        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Name:"));
        add(nameField);

        add(new JLabel("Phone:"));
        add(phoneField);

        add(new JLabel("Purpose:"));
        add(purposeField);

        add(saveButton);
        add(cancelButton);
    }

    private void setupActions() {

        saveButton.addActionListener(e -> saveVisitor());

        cancelButton.addActionListener(e -> dispose());
    }

    private void saveVisitor() {

        String name =
            nameField.getText().trim();

        String phone =
            phoneField.getText().trim();

        String purpose =
            purposeField.getText().trim();

        if(!validateInput(name, phone, purpose))
            return;

        boolean success =
            VisitorDAO.insertVisitor(name, phone, purpose);

        if(success) {

            JOptionPane.showMessageDialog(
                this,
                "Visitor added successfully."
            );

            dispose();
        }
        else {

            JOptionPane.showMessageDialog(
                this,
                "Error adding visitor."
            );
        }
    }

    private boolean validateInput(String name,
                                  String phone,
                                  String purpose) {

        if(name.isEmpty() ||
           !name.matches("[a-zA-Z ]+")) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid name."
            );

            return false;
        }

        if(!phone.matches("\\d{10}")) {

            JOptionPane.showMessageDialog(
                this,
                "Phone must be exactly 10 digits."
            );

            return false;
        }

        if(purpose.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Purpose cannot be empty."
            );

            return false;
        }

        return true;
    }
}