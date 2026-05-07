package com.visitorApp.gui;

import javax.swing.*;
import java.awt.*;

import com.visitorApp.session.SessionManager;

public class DashboardFrame extends JFrame {

    private JButton addVisitorButton;
    private JButton displayVisitorButton;
    private JButton searchVisitorButton;
    private JButton updateVisitorButton;
    private JButton deleteVisitorButton;
    private JButton createUserButton;
    private JButton logoutButton;

    public DashboardFrame() {

        setTitle("Visitor Management System - Dashboard");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initializeComponents();
        buildLayout();
        applyRolePermissions();
    }

    private void initializeComponents() {

        addVisitorButton = new JButton("Add Visitor");
        displayVisitorButton = new JButton("Display Visitors");
        searchVisitorButton = new JButton("Search Visitor");
        updateVisitorButton = new JButton("Update Visitor");
        deleteVisitorButton = new JButton("Delete Visitor");
        createUserButton = new JButton("Create User");
        logoutButton = new JButton("Logout");

        // Connect buttons
        addVisitorButton.addActionListener(e ->
            new AddVisitorFrame().setVisible(true)
        );

        displayVisitorButton.addActionListener(e ->
            new DisplayVisitorFrame().setVisible(true)
        );

        searchVisitorButton.addActionListener(e ->
            new SearchVisitorFrame().setVisible(true)
        );

        updateVisitorButton.addActionListener(e ->
            new UpdateVisitorFrame().setVisible(true)
        );

        deleteVisitorButton.addActionListener(e ->
            new DeleteVisitorFrame().setVisible(true)
        );

        createUserButton.addActionListener(e ->
            new CreateUserFrame().setVisible(true)
        );

        logoutButton.addActionListener(e -> logout());
    }

    private void buildLayout() {

        // Outer panel centers everything
        JPanel outerPanel = new JPanel(new GridBagLayout());

        // Inner panel holds dashboard controls
        JPanel dashboardPanel = new JPanel();
        dashboardPanel.setLayout(new BoxLayout(dashboardPanel, BoxLayout.Y_AXIS));
        dashboardPanel.setPreferredSize(new Dimension(300, 350));

        JLabel welcomeLabel = new JLabel(
            "Welcome " + capitalize(SessionManager.role),
            SwingConstants.CENTER
        );

        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        dashboardPanel.add(welcomeLabel);
        dashboardPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        addCenteredButton(dashboardPanel, addVisitorButton);
        addCenteredButton(dashboardPanel, displayVisitorButton);
        addCenteredButton(dashboardPanel, searchVisitorButton);
        addCenteredButton(dashboardPanel, updateVisitorButton);
        addCenteredButton(dashboardPanel, deleteVisitorButton);
        addCenteredButton(dashboardPanel, createUserButton);

        dashboardPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        addCenteredButton(dashboardPanel, logoutButton);

        outerPanel.add(dashboardPanel);

        add(outerPanel, BorderLayout.CENTER);
    }

    private void addCenteredButton(JPanel panel, JButton button) {

        button.setMaximumSize(new Dimension(250, 35));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(button);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    private void applyRolePermissions() {

        if("USER".equalsIgnoreCase(SessionManager.role)) {

            updateVisitorButton.setVisible(false);
            deleteVisitorButton.setVisible(false);
            createUserButton.setVisible(false);
        }
    }

    private void logout() {

        SessionManager.username = null;
        SessionManager.role = null;

        dispose();

        new LoginFrame().setVisible(true);
    }

    private String capitalize(String text) {

        return text.substring(0,1).toUpperCase()
             + text.substring(1).toLowerCase();
    }
}