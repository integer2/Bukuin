/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.tablemaker;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author IchsanN
 */
public class BookTable extends AbstrackTableMaker {

    public BookTable() {
    }

    public BookTable(ResultSet rs, List<Integer> CL) throws SQLException {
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
        String format = "| %" + CL.get(0) + "d | %-" + CL.get(1) + "s | %-" + CL.get(2) + "s | %-" + CL.get(3) + "s | %-" + CL.get(4) + "s | %-" + CL.get(5) + "s |%n";

        System.out.println(rowVert);
        System.out.format(headerFormat, columnName.toArray());
        System.out.println(rowVert);
        while (rs.next()) {
            System.out.format(format, rs.getInt("ID"), rs.getString("KategoriID"), rs.getString("Judul"), rs.getString("Penulis"), rs.getString("Penerbit"), rs.getInt("Tahun_Terbit"));
        }
        System.out.println(rowVert);
        rs.beforeFirst();
    }

}
