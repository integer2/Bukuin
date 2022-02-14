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
public class PeminjamanTable extends AbstrackTableMaker {

    public PeminjamanTable(ResultSet rs, List<Integer> CL) throws SQLException {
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
        while (rs.next()) {
            System.out.format(format, rs.getString("ID"), rs.getString("UID"), rs.getString("BukuID"), rs.getString("Tanggal_Peminjaman").substring(0, 19), rs.getString("Tanggal_Berakhir").substring(0, 19), rs.getString("Status"));
        }
        System.out.println(rowVert);
    }

}
