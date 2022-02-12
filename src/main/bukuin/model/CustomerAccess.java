/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import java.sql.ResultSet;

/**
 *
 * @author IchsanN
 */
public interface CustomerAccess {
    public void daftarBuku(ResultSet setBuku);
    public void daftarPinjaman();
    public ResultSet cariBuku();
    public void pinjamBuku();
    public void updateNama();
    public void updateEmail();
    public void updateUsername();
}
