package com.visitorApp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.visitorApp.model.User;
import com.visitorApp.util.DatabaseConnection;

public class UserDAO {

    public static User login(String username, String password) {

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

                User user =
                    new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                    );

                con.close();

                return user;
            }

            con.close();
        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public static boolean createUser(String username,
                                     String password,
                                     String role) {

        try {

            Connection con =
                DatabaseConnection.getConnection();

            String sql =
                "INSERT INTO users (username, password, role) " +
                "VALUES (?, ?, ?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ps.executeUpdate();

            con.close();

            return true;
        }
        catch(Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}