package com.visitorApp.console;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.visitorApp.util.DatabaseConnection;

public class CreateUserModule {

    public static void createUser() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== Create New User =====");

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();

        while(username.isEmpty()) {
            System.out.print("Username cannot be empty. Enter username: ");
            username = sc.nextLine().trim();
        }

        System.out.print("Enter password: ");
        String password = sc.nextLine().trim();

        while(password.isEmpty()) {
            System.out.print("Password cannot be empty. Enter password: ");
            password = sc.nextLine().trim();
        }

        System.out.print("Enter role (ADMIN/USER): ");
        String role = sc.nextLine().trim().toUpperCase();

        while(!role.equals("ADMIN") && !role.equals("USER")) {
            System.out.print("Invalid role. Enter ADMIN or USER: ");
            role = sc.nextLine().trim().toUpperCase();
        }

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql =
                "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ps.executeUpdate();

            System.out.println("User created successfully.");

            con.close();

        }
        catch(SQLException e) {

            if(e.getErrorCode() == 1062) {

                System.out.println("Username already exists.");

            }
            else {

                System.err.println("Error creating user: " + e.getMessage());

            }

        }
        catch(Exception e) {

            System.err.println("Error creating user: " + e.getMessage());

        }

    }

}