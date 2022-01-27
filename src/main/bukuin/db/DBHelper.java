/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.db;

import main.bukuin.util.DBEnv;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBHelper {
    private static Connection connection = null;

    public static Connection getConnection() throws Exception {
        if(connection == null) {
            connection = DriverManager.getConnection(DBEnv.url, DBEnv.user, DBEnv.password);
        }
        return connection;
    }
}
