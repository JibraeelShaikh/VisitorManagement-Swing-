package com.visitorApp.console;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.visitorApp.util.DatabaseConnection;

public class DatabaseDelete {

    public static void deleteEntries() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter visitor ID to delete:\n");

        int id = sc.nextInt();

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "DELETE FROM visitors WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rowsAffected = ps.executeUpdate();

            if(rowsAffected > 0) {

                System.out.println("Entry deleted successfully!\n");

            }
            else {

                System.out.println("Visitor ID not found.");

            }

            con.close();

        }

        catch(SQLException e) {

            System.err.println("Error deleting entry: " + e.getMessage());

        }

    }

}