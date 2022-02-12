/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.tablemaker;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author IchsanN
 */
public abstract class AbstrackTableMaker {

    protected ResultSet rs;
    protected int width;
    protected int margin = 2;
    protected int columnCount;
    protected ResultSetMetaData metaData;
    protected String rowVert = "";
    protected final String VERT = "-";
    protected final String HOR = "|";
    protected final String PL = "+";
    protected List<Integer> CL;

    public AbstrackTableMaker() {
    }

    public AbstrackTableMaker(ResultSet rs, List<Integer> CL) throws SQLException {
        this.rs = rs;
        this.CL = CL;
        metaData = rs.getMetaData();
        columnCount = metaData.getColumnCount();
    }

    public void setRs(ResultSet rs) throws SQLException {
        this.rs = rs;
        metaData = rs.getMetaData();
        columnCount = metaData.getColumnCount();
    }

    public void setCL(List<Integer> CL) {
        try {
            for (int i = 1; i <= columnCount; i++) {
                if (metaData.getColumnName(i).length() > CL.get(i - 1)) {
                    CL.set(i - 1, metaData.getColumnName(i).length());
                }
            }
            this.CL = CL;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    protected void setWidth() {
        int sumLen = 0;
        for (Integer i : CL) {
            sumLen += i;
        }
        width = (columnCount + 1) + sumLen + (2 * columnCount);
    }

    protected void setRowVert() {
        for (int i = 0; i < width; i++) {
            if (i == 0) {
                rowVert += PL;
            } else if (i == width - 1) {
                rowVert += PL;
            } else {
                rowVert += VERT;
            }
        }
    }

    public abstract void display() throws SQLException;
}
