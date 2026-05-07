package com.visitorApp.console;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.visitorApp.util.DatabaseConnection;

public class DatabaseInsert {

    public static void saveEntry(String entry) {

        try {

            String parts[] = entry.split("\\|");

            String timestamp = parts[0].trim();
            String name = parts[1].trim();
            String phone = parts[2].trim();
            String purpose = parts[3].trim();

            Connection con = DatabaseConnection.getConnection();

            String sql =
                "INSERT INTO visitors (timestamp, name, phone, purpose) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, timestamp);
            ps.setString(2, name);
            ps.setString(3, phone);
            ps.setString(4, purpose);

            ps.executeUpdate();

            System.out.println("Entry saved successfully!");

            con.close();

        }

        catch(SQLException e) {

            // Detect duplicate phone error
            if(e.getErrorCode() == 1062) {

                System.out.println("Visitor with this phone number already exists!");

            }
            else {

                System.err.println("Error while writing:  " + e.getMessage());

            }

        }

        catch(Exception e) {

            System.err.println("Error while writing:  " + e.getMessage());

        }

    }

}