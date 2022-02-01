/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static final String DATABASENAME = "bukuin_db";
    static final String URL = "jdbc:mysql://localhost:3306/" + DATABASENAME;
    static final String USER = "root";
    static final String PASSWORD = "";

    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }

    public static boolean isConnected() {
        try {
            DBConnection.getConnection();
            return true;
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal, Database Tidak Terhubung!");
        }
        return false;
    }
}
