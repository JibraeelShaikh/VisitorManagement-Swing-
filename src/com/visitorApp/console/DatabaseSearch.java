package com.visitorApp.console;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.visitorApp.util.DatabaseConnection;

public class DatabaseSearch {

    public static void searchEntries() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\nSearch Visitor By:\n");
        System.out.println("1. Visitor ID");
        System.out.println("2. Name");
        System.out.println("3. Phone");
        System.out.println("4. Purpose");
        System.out.println("5. Show All");

        System.out.println("Enter choice:");

        int choice = sc.nextInt();
        sc.nextLine();

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = null;

            switch(choice) {

                case 1:

                    System.out.println("Enter visitor ID:");

                    int id = sc.nextInt();

                    ps = con.prepareStatement(
                        "SELECT * FROM visitors WHERE id=?");

                    ps.setInt(1, id);

                    break;

                case 2:

                    System.out.println("Enter name:");

                    String name = sc.nextLine();

                    ps = con.prepareStatement(
                        "SELECT * FROM visitors WHERE name LIKE ?");

                    ps.setString(1, "%" + name + "%");

                    break;

                case 3:

                    System.out.println("Enter phone:");

                    String phone = sc.nextLine();

                    ps = con.prepareStatement(
                        "SELECT * FROM visitors WHERE phone=?");

                    ps.setString(1, phone);

                    break;

                case 4:

                    System.out.println("Enter purpose:");

                    String purpose = sc.nextLine();

                    ps = con.prepareStatement(
                        "SELECT * FROM visitors WHERE purpose LIKE ?");

                    ps.setString(1, "%" + purpose + "%");

                    break;

                case 5:

                    ps = con.prepareStatement(
                        "SELECT * FROM visitors");

                    break;

                default:

                    System.out.println("Invalid choice.");

                    con.close();

                    return;

            }

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\nSearch Results:\n");

            while(rs.next()) {

                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("timestamp") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("phone") + " | " +
                    rs.getString("purpose")
                );

                found = true;

            }

            if(!found) {

                System.out.println("No matching visitor found.");

            }
            
            System.out.println();

            con.close();

        }

        catch(Exception e) {

            System.err.println("Error during search: " + e.getMessage());

        }

    }

}