package com.visitorApp.console;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.visitorApp.session.SessionManager;
import com.visitorApp.util.DatabaseConnection;

public class LoginModule {

    public static boolean login() {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== LOGIN =====");

            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            try {

                Connection con =
                    DatabaseConnection.getConnection();

                String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";

                PreparedStatement ps =
                    con.prepareStatement(sql);

                ps.setString(1, username);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if(rs.next()) {

                    SessionManager.username =
                        rs.getString("username");

                    SessionManager.role =
                        rs.getString("role");

                    System.out.println("\nLogin successful. Welcome " + SessionManager.role+"!");

                    con.close();

                    return true;

                }
                else {

                    System.out.println(
                        "Invalid username or password. Try again.");

                }

                con.close();

            }

            catch(Exception e) {

                System.err.println(
                    "Login error: " + e.getMessage());

            }

        }

    }

}