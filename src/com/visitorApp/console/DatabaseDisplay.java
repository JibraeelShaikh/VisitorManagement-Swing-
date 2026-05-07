package com.visitorApp.console;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.visitorApp.util.DatabaseConnection;

public class DatabaseDisplay {

    public static void displayAll() {

        try {

            Connection con = DatabaseConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM visitors");

            System.out.println("\nVisitor Entries:");

            boolean found = false;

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
                System.out.println("No entries found.");
            }

            con.close();

        }

        catch(Exception e) {

            System.err.println("Error reading file: " + e.getMessage());

        }

    }

}