package com.visitorApp.gui;

import javax.swing.*;
import java.awt.*;

import com.visitorApp.dao.UserDAO;
import com.visitorApp.model.User;
import com.visitorApp.session.SessionManager;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("Visitor Management System - Login");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initializeComponents();
    }

    private void initializeComponents() {

        // Main container with center alignment
        JPanel mainPanel = new JPanel(new GridBagLayout());

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setPreferredSize(new Dimension(300, 120));

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        loginButton = new JButton("Login");

        loginButton.addActionListener(e -> performLogin());

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);

        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        formPanel.add(new JLabel());
        formPanel.add(loginButton);

        mainPanel.add(formPanel);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void performLogin() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if(username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Username and password cannot be empty."
            );
            return;
        }

        User user = UserDAO.login(username, password);

        if(user != null) {

            SessionManager.username = user.getUsername();
            SessionManager.role = user.getRole();

            JOptionPane.showMessageDialog(
                this,
                "Welcome " + capitalize(user.getRole())
            );

            dispose();

            new DashboardFrame().setVisible(true);
        }
        else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password."
            );
        }
    }

    private String capitalize(String text) {

        return text.substring(0,1).toUpperCase()
             + text.substring(1).toLowerCase();
    }
}