/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.tablemaker;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author IchsanN
 */
public class UserTable extends AbstrackTableMaker{

    public UserTable(ResultSet rs, List<Integer> CL) throws SQLException {
        super(rs, CL);
    }

    @Override
    public void display() throws SQLException {
        setCL();
        setWidth();
        setRowVert();
        List<String> columnName = new ArrayList<>();
        for (int i = 1; i <= columnCount; i++) {
            columnName.add(metaData.getColumnName(i));
        }

        String headerFormat = "| %-" + (CL.get(0).toString().length() + 3) + "s | %-" + CL.get(1) + "s | %-" + CL.get(2) + "s | %-" + CL.get(3) + "s | %-" + CL.get(4) + "s | %-" + CL.get(5) + "s |%n";
        String format = "| %0" + (CL.get(0).toString().length() + 3) + "d | %-" + CL.get(1) + "s | %-" + CL.get(2) + "s | %-" + CL.get(3) + "s | %-" + CL.get(4) + "s | %-" + CL.get(5) + "s |%n";

        System.out.println(rowVert);
        System.out.format(headerFormat, columnName.toArray());
        System.out.println(rowVert);
        while (rs.next()) {
            System.out.format(format, rs.getInt("UID"), rs.getString("Nama"), rs.getString("Email"), rs.getString("Username"), rs.getString("Password"), rs.getDate("Tanggal_Dibuat").toString());
        }
        System.out.println(rowVert);
    }
}
