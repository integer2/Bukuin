/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import main.bukuin.db.DBConnection;

/**
 *
 * @author IchsanN
 */
public class BookRepository {
    String query;
    public void save() {
        
    }
    
    public ResultSet selectAll() throws SQLException {
        query = "SELECT * FROM buku";
        return DBConnection.getConnection().createStatement().executeQuery(query);
    }
    
    public int getMaxLength(String column) throws SQLException {
        query = "SELECT max(char_length("+column+")) FROM buku";
        ResultSet rs = DBConnection.getConnection().createStatement().executeQuery(query);
        if(rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }
    
}
