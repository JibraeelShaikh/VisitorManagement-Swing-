package com.visitorApp.gui;

import javax.swing.*;
import java.awt.*;

import com.visitorApp.dao.UserDAO;

public class CreateUserFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;

    private JButton createButton;
    private JButton cancelButton;

    public CreateUserFrame() {

        setTitle("Create New User");
        setSize(400, 250);
        setLocationRelativeTo(null);

        initializeComponents();
        setupLayout();
        setupActions();
    }

    private void initializeComponents() {

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        roleComboBox =
            new JComboBox<>(new String[]{"USER", "ADMIN"});

        createButton = new JButton("Create");
        cancelButton = new JButton("Cancel");
    }

    private void setupLayout() {

        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Username:"));
        add(usernameField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(new JLabel("Role:"));
        add(roleComboBox);

        add(createButton);
        add(cancelButton);
    }

    private void setupActions() {

        createButton.addActionListener(e -> createUser());

        cancelButton.addActionListener(e -> dispose());
    }

    private void createUser() {

        String username =
            usernameField.getText().trim();

        String password =
            new String(passwordField.getPassword()).trim();

        String role =
            roleComboBox.getSelectedItem().toString();

        if(username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Username and password cannot be empty."
            );

            return;
        }

        boolean success =
            UserDAO.createUser(username, password, role);

        if(success) {

            JOptionPane.showMessageDialog(
                this,
                "User created successfully."
            );

            dispose();
        }
        else {

            JOptionPane.showMessageDialog(
                this,
                "Error creating user. Username may already exist."
            );
        }
    }
}