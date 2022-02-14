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
public class UserTable extends AbstrackTableMaker {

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

        String headerFormat = "| %-" + CL.get(0) + "s | %-" + CL.get(1) + "s | %-" + CL.get(2) + "s | %-" + CL.get(3) + "s | %-" + CL.get(4) + "s | %-" + CL.get(5) + "s |%n";
        String format = "| %-" + CL.get(0) + "s | %-" + CL.get(1) + "s | %-" + CL.get(2) + "s | %-" + CL.get(3) + "s | %-" + CL.get(4) + "s | %-" + CL.get(5) + "s |%n";

        System.out.println(rowVert);
        System.out.format(headerFormat, columnName.toArray());
        System.out.println(rowVert);
        List<String> rowValue = new ArrayList<>();
        
        while (rs.next()) {
            for (int i = 1; i <= columnCount; i++) {
                rowValue.add(rs.getString(i));
            }
            System.out.format(format, rowValue.toArray());
            rowValue.clear();
        }
        System.out.println(rowVert);
    }
}
