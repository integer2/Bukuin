/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import main.bukuin.db.DBConnection;
import main.bukuin.entity.Book;
import main.bukuin.entity.User;

/**
 *
 * @author IchsanN
 */
public class PeminjamanRepository {

    private String query;

    public int updateStatus() throws SQLException {
        query = "UPDATE peminjaman SET status = 'Kembali' WHERE CURDATE() > Tanggal_Berakhir;";
        return DBConnection.getConnection().createStatement().executeUpdate(query);
    }

    public ResultSet selectAll() throws SQLException {
        updateStatus();
        query = "SELECT * FROM peminjaman";
        return DBConnection.getConnection().createStatement().executeQuery(query);
    }

    public int getMaxLength(String column) throws SQLException {
        query = "SELECT max(char_length(" + column + ")) FROM peminjaman";
        ResultSet rs = DBConnection.getConnection().createStatement().executeQuery(query);
        if (rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }

    public int pinjam(User user, Book book, int lamaHari) throws SQLException, Exception {
        updateStatus();
        if (isDipinjam(user, book)) {
            throw new Exception("Buku Sudah Dipinjam");
        }
        query = "INSERT INTO peminjaman (uid, bukuid, tanggal_berakhir, status) "
                + "VALUES (?, ?, DATE_ADD(NOW(), INTERVAL ? DAY), ?)";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setInt(1, user.getUID());
        ps.setInt(2, book.getId());
        ps.setInt(3, lamaHari);
        ps.setString(4, "Dipinjam");
        return ps.executeUpdate();
    }

    public boolean isDipinjam(User user, Book book) throws SQLException {
        updateStatus();
        query = "SELECT buku.id FROM buku JOIN peminjaman ON buku.id = peminjaman.bukuID WHERE peminjaman.uid=? AND peminjaman.bukuID=? AND status='Dipinjam'";
        PreparedStatement ps1 = DBConnection.getConnection().prepareStatement(query);
        ps1.setInt(1, user.getUID());
        ps1.setInt(2, book.getId());
        if (ps1.executeQuery().next()) {
            return true;
        }
        return false;
    }

    public ResultSet selectPeminjaman(User user) throws SQLException {
        updateStatus();
        query = "SELECT buku.id, buku.judul, buku.penulis, buku.penerbit, buku.tahun_terbit, peminjaman.tanggal_berakhir FROM buku JOIN peminjaman ON buku.id = peminjaman.bukuID WHERE uid=? AND status=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setInt(1, user.getUID());
        ps.setString(2, "Dipinjam");
        return ps.executeQuery();
    }

    public int peminjamanCount(User user) throws SQLException {
        updateStatus();
        query = "SELECT COUNT(*) AS JUMLAH FROM buku JOIN peminjaman ON buku.id=peminjaman.bukuid WHERE status='Dipinjam' AND uid=?";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setInt(1, user.getUID());
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            return rs.getInt("Jumlah");
        }
        return 0;
    }

    public int kembalikanPinjaman(User user, Book book) throws SQLException {
        if (!isDipinjam(user, book)) {
            return 0;
        }
        query = "UPDATE peminjaman SET status='Kembali' WHERE UID=? AND bukuID=? AND status='Dipinjam'";
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setInt(1, user.getUID());
        ps.setInt(2, book.getId());
        return ps.executeUpdate();
    }
}
