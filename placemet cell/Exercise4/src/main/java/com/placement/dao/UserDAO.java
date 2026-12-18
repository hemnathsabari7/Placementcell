package com.placement.dao;

import java.sql.*;
import java.util.*;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

import com.placement.util.DBUtil;
import com.placement.model.User;

public class UserDAO {

    // Password hashing
    private String hashPassword(String password)
            throws Exception {

        MessageDigest md =
            MessageDigest.getInstance("SHA-256");

        byte[] bytes = md.digest(
            password.getBytes(StandardCharsets.UTF_8)
        );

        StringBuilder sb = new StringBuilder();

        for(byte b : bytes) {
            sb.append(String.format("%02x", b & 0xff));
        }

        return sb.toString();
    }

    // Register user
    public boolean register(String username,
                            String email,
                            String password)
                            throws Exception {

        String sql =
            "INSERT INTO PLACEMENT_USERS " +
            "(USERNAME, EMAIL, PASSWORD) VALUES (?, ?, ?)";

        try(Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, hashPassword(password));

            return ps.executeUpdate() > 0;
        }
    }

    // Validate login
    public boolean login(String username,
                         String password)
                         throws Exception {

        String sql =
            "SELECT ID FROM PLACEMENT_USERS " +
            "WHERE USERNAME = ? AND PASSWORD = ?";

        try(Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hashPassword(password));

            try(ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Get all registered users
    public List<User> getAllUsers() throws Exception {

        List<User> users = new ArrayList<>();


String sql =
    "SELECT ID, USERNAME, EMAIL, " +
    "DATE_FORMAT(CREATED, '%Y-%m-%d') AS CREATED " +
    "FROM PLACEMENT_USERS ORDER BY ID";


        try(Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while(rs.next()) {

                User u = new User(
                    rs.getInt("ID"),
                    rs.getString("USERNAME"),
                    rs.getString("EMAIL"),
                    rs.getString("CREATED")
                );

                users.add(u);
            }
        }

        return users;
    }
}