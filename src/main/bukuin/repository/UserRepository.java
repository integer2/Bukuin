/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.Scanner;
import main.bukuin.db.DBConnection;
import main.bukuin.model.Admin;
import main.bukuin.model.Customer;
import main.bukuin.model.Owner;
import main.bukuin.entity.User;
import main.bukuin.util.UserValidation;

/**
 *
 * @author IchsanN
 */
public class UserRepository {

    private String query;

    public void save(User user) {
        try {
            query = "INSERT INTO user (nama, email, username, password, RoleID) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement saveUser = DBConnection.getConnection().prepareStatement(query);
            saveUser.setString(1, user.getNama());
            saveUser.setString(2, user.getEmail());
            saveUser.setString(3, user.getUsername());
            saveUser.setString(4, user.getPassword());
            saveUser.setInt(5, user.getRole());
            saveUser.execute();
        } catch (SQLException ex) {
            System.out.println("Tidak Bisa Menambahkan User Baru" + ex.getMessage());
        }
    }

    public int update(User user) throws SQLException {
        query = "UPDATE user SET nama=?, email=?, username=?, password=? WHERE uid=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setString(1, user.getNama());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getUsername());
        ps.setString(4, user.getPassword());
        ps.setInt(5, user.getUID());
        return ps.executeUpdate();
    }

    public User getUser(String email) throws SQLException {
        query = "SELECT * FROM user WHERE BINARY email=? AND RoleID = 3";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        if (!rs.next()) {
            return null;
        }

        User user = new User();
        user.setUID(rs.getInt("UID"));
        user.setNama(rs.getString("Nama"));
        user.setEmail(rs.getString("Email"));
        user.setUsername(rs.getString("Username"));
        user.setPassword(rs.getString("Password"));
        user.setRole(rs.getInt("RoleID"));
        return user;
    }

    public User selectAccount(String username, String password) throws SQLException {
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
            user = new Owner(UID, nama, email, username, password, roleID);
        } else if (roleName.equalsIgnoreCase("Admin")) {
            user = new Admin(UID, nama, email, username, password, roleID);
        } else if (roleName.equalsIgnoreCase("Customer")) {
            user = new Customer(UID, nama, email, username, password, roleID);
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
        query = "SELECT role.nama FROM role, user WHERE user.RoleId=? AND role.id=?";
        PreparedStatement selectRoleName = DBConnection.getConnection().prepareStatement(query);
        selectRoleName.setInt(1, roleId);
        selectRoleName.setInt(2, roleId);
        ResultSet rs = selectRoleName.executeQuery();
        if (!rs.next()) {
            throw new RuntimeException("Role Tidak Ditemukan!");
        }
        return rs.getString(1);
    }

    public ResultSet selectAll(String roleName) throws SQLException {
        query = "SELECT UID, user.nama, email, username, password, tanggal_dibuat FROM user, role WHERE user.roleid=role.id AND role.nama=\"" + roleName + "\"";
        return DBConnection.getConnection().createStatement().executeQuery(query);
    }

    public int getMaxLength(String column, String roleName) throws SQLException {
        query = "SELECT max(char_length(user." + column + ")) FROM user, role WHERE user.roleid=role.id AND role.nama=\"" + roleName + "\"";
        ResultSet rs = DBConnection.getConnection().createStatement().executeQuery(query);
        if (rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }

    public int deleteAdmin(int uid) throws SQLException {
        query = "DELETE FROM user WHERE user.roleid=(SELECT DISTINCT roleid FROM user, role WHERE user.roleid=role.id AND role.nama=\"Admin\") AND uid=?";
        PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
        stmt.setInt(1, uid);
        return stmt.executeUpdate();
    }

    public int deleteCustomer(int uid) throws SQLException {
        query = "DELETE FROM user WHERE user.roleid=(SELECT DISTINCT roleid FROM user, role WHERE user.roleid=role.id AND role.nama=\"Customer\") AND uid=?";
        PreparedStatement stmt = DBConnection.getConnection().prepareStatement(query);
        stmt.setInt(1, uid);
        return stmt.executeUpdate();
    }

    public boolean addUser(int roleID) {
        boolean success = false;
        Scanner scan = new Scanner(System.in);
        User newUser = new User();
        System.out.print("Nama     : ");
        newUser.setNama(scan.nextLine());
        System.out.print("Email    : ");
        newUser.setEmail(scan.nextLine());
        System.out.print("Username : ");
        newUser.setUsername(scan.nextLine());
        System.out.print("Password : ");
        newUser.setPassword(scan.nextLine());
        newUser.setRole(roleID);
        try {
            if (UserValidation.isNameValid(newUser.getNama()) && UserValidation.isEmailValid(newUser.getEmail()) && UserValidation.isUsernameValid(newUser.getUsername()) && UserValidation.isPasswordValid(newUser.getPassword())) {
                if (UserValidation.isEmailExist(newUser.getEmail()) && UserValidation.isUsernameExist(newUser.getUsername())) {
                    this.save(newUser);
                    success = true;
                }
            }
        } catch (Exception e) {
            System.out.print(e.getMessage() + "...");
        }
        return success;
    }
}
