package com.visitorApp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.visitorApp.model.Visitor;
import com.visitorApp.util.DatabaseConnection;

public class VisitorDAO {

    public static boolean insertVisitor(String name,
                                        String phone,
                                        String purpose) {

        try {

            Connection con =
                DatabaseConnection.getConnection();

            String sql =
                "INSERT INTO visitors (timestamp, name, phone, purpose) " +
                "VALUES (NOW(), ?, ?, ?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, purpose);

            ps.executeUpdate();

            con.close();

            return true;
        }
        catch(Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public static List<Visitor> getAllVisitors() {

        List<Visitor> list = new ArrayList<>();

        try {

            Connection con =
                DatabaseConnection.getConnection();

            String sql =
                "SELECT * FROM visitors ORDER BY id DESC";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Visitor visitor =
                    new Visitor(
                        rs.getInt("id"),
                        rs.getTimestamp("timestamp").toLocalDateTime(),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("purpose")
                    );

                list.add(visitor);
            }

            con.close();
        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public static Visitor getVisitorById(int id) {

        try {

            Connection con =
                DatabaseConnection.getConnection();

            String sql =
                "SELECT * FROM visitors WHERE id=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                Visitor visitor =
                    new Visitor(
                        rs.getInt("id"),
                        rs.getTimestamp("timestamp").toLocalDateTime(),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("purpose")
                    );

                con.close();

                return visitor;
            }

            con.close();
        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public static boolean updateVisitor(int id,
                                        String name,
                                        String phone,
                                        String purpose) {

        try {

            Connection con =
                DatabaseConnection.getConnection();

            String sql =
                "UPDATE visitors SET name=?, phone=?, purpose=? " +
                "WHERE id=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, purpose);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;
        }
        catch(Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    
    public static boolean deleteVisitor(int id) {

        try {

            Connection con =
                DatabaseConnection.getConnection();

            String sql =
                "DELETE FROM visitors WHERE id=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;
        }
        catch(Exception e) {

            e.printStackTrace();

            return false;
        }
    }
    public static List<Visitor> searchVisitors(String field, String value) {

        List<Visitor> list = new ArrayList<>();

        try {

            Connection con =
                DatabaseConnection.getConnection();

            String sql =
                "SELECT * FROM visitors WHERE " + field + " LIKE ?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, "%" + value + "%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Visitor visitor =
                    new Visitor(
                        rs.getInt("id"),
                        rs.getTimestamp("timestamp").toLocalDateTime(),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("purpose")
                    );

                list.add(visitor);
            }

            con.close();
        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}