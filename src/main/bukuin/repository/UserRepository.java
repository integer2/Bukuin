/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import main.bukuin.db.DBConnection;
import main.bukuin.entity.Admin;
import main.bukuin.entity.Customer;
import main.bukuin.entity.Owner;
import main.bukuin.entity.User;
import main.bukuin.exception.UserNotFoundException;

/**
 *
 * @author IchsanN
 */
public class UserRepository {

    private String query;

    public void save(String nama, String email, String username, String password, int roleID) throws SQLException {
        query = "INSERT INTO user (nama, email, username, password, RoleID) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement saveUser = DBConnection.getConnection().prepareStatement(query);
        saveUser.setString(1, nama);
        saveUser.setString(2, email);
        saveUser.setString(3, username);
        saveUser.setString(4, password);
        saveUser.setInt(5, roleID);
        saveUser.execute();
    }

    public void update() {
        
    }

    public User select(String username, String password) throws SQLException, UserNotFoundException {
        query = "SELECT * FROM user WHERE BINARY username=? AND BINARY password=?";
        PreparedStatement selectUser = DBConnection.getConnection().prepareStatement(query);
        selectUser.setString(1, username);
        selectUser.setString(2, password);
        ResultSet rs = selectUser.executeQuery();
        
        if (!rs.next()) {
            return null;
        }

        User user = null;
        int UID, roleID;
        String nama, email, roleName;
        
        UID = rs.getInt("UID");
        nama = rs.getString("Nama");
        email = rs.getString("Email");
        roleID = rs.getInt("RoleID");
        roleName = getRoleName(roleID);

        if (roleName.equalsIgnoreCase("Owner")) {
            user = new Owner(email, nama, email, username, password, roleID);
        } else if (roleName.equalsIgnoreCase("Admin")) {
            user = new Admin(email, nama, email, username, password, roleID);
        } else if (roleName.equalsIgnoreCase("Customer")) {
            user = new Customer(email, nama, email, username, password, roleID);
        }
        
        selectUser.close();
        rs.close();
        return user;
    }
    
    public ResultSet selectEmail(String email) throws SQLException {
        query = "SELECT * FROM user WHERE email=?";
        PreparedStatement emailStmt = DBConnection.getConnection().prepareStatement(query);
        emailStmt.setString(1, email);
        return emailStmt.executeQuery();
    }
    
    public ResultSet selectUsername(String username) throws SQLException {
        query = "SELECT * FROM user WHERE username=?";
        PreparedStatement usernameStmt = DBConnection.getConnection().prepareStatement(query);
        usernameStmt.setString(1, username);
        return usernameStmt.executeQuery();
    }

    public ResultSet selectAll() throws SQLException {
        query = "SELECT * FROM user";
        return DBConnection.getConnection().createStatement().executeQuery(query);
    }

    public String getRoleName(int roleId) throws SQLException {
        query = "SELECT role.nama FROM role, user WHERE user.RoleId=? && role.id=?";
        PreparedStatement selectRoleName = DBConnection.getConnection().prepareStatement(query);
        selectRoleName.setInt(1, roleId);
        selectRoleName.setInt(2, roleId);
        ResultSet rs = selectRoleName.executeQuery();
        if (!rs.next()) {
            throw new RuntimeException("Role Tidak Ditemukan!");
        }
        return rs.getString(1);
    }
    
    public void showUser() {
        
    }
}
