package com.visitorApp.console;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.visitorApp.util.DatabaseConnection;

public class UpdateModule {

    public static void updateVisitor() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter visitor ID to update:\n");

        int id = sc.nextInt();
        sc.nextLine();

        try {

            Connection con = DatabaseConnection.getConnection();

            String selectSql = "SELECT * FROM visitors WHERE id=?";

            PreparedStatement selectPs =
                con.prepareStatement(selectSql);

            selectPs.setInt(1, id);

            ResultSet rs = selectPs.executeQuery();

            if(!rs.next()) {

                System.out.println("Visitor ID not found.");

                con.close();

                return;

            }

            String currentName = rs.getString("name");
            String currentPhone = rs.getString("phone");
            String currentPurpose = rs.getString("purpose");

            System.out.println("Current details:");

            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("timestamp") + " | " +
                currentName + " | " +
                currentPhone + " | " +
                currentPurpose
            );

            // Name update

            System.out.println(
                "Enter new name (press Enter to keep same):");

            String name = sc.nextLine().trim();

            if(name.isEmpty()) {

                name = currentName;

            }
            else {

                while(!name.matches("[a-zA-Z ]+")) {

                    System.out.println(
                        "Invalid name! Only alphabets allowed.");

                    name = sc.nextLine().trim();

                }

            }

            // Phone update

            System.out.println(
                "Enter new phone (press Enter to keep same):");

            String phone = sc.nextLine().trim();

            if(phone.isEmpty()) {

                phone = currentPhone;

            }
            else {

                while(!phone.matches("\\d{10}")) {

                    System.out.println(
                        "Phone number must be 10 digits!");

                    phone = sc.nextLine().trim();

                }

            }

            // Purpose update

            System.out.println(
                "Enter new purpose (press Enter to keep same):");

            String purpose = sc.nextLine().trim();

            if(purpose.isEmpty()) {

                purpose = currentPurpose;

            }

            String updateSql =
                "UPDATE visitors SET name=?, phone=?, purpose=? WHERE id=?";

            PreparedStatement updatePs =
                con.prepareStatement(updateSql);

            updatePs.setString(1, name);
            updatePs.setString(2, phone);
            updatePs.setString(3, purpose);
            updatePs.setInt(4, id);

            updatePs.executeUpdate();

            System.out.println("Visitor updated successfully!\n");

            con.close();

        }

        catch(SQLException e) {

            if(e.getErrorCode() == 1062) {

                System.out.println(
                    "Phone number already exists.");

            }
            else {

                System.err.println(
                    "Error updating visitor: " + e.getMessage());

            }

        }

        catch(Exception e) {

            System.err.println(
                "Error updating visitor: " + e.getMessage());

        }

    }

}