/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import main.bukuin.db.DBConnection;
import main.bukuin.entity.Book;

/**
 *
 * @author IchsanN
 */
public class BookRepository {

    String query;

    public int save(Book book) throws SQLException {
        query = "INSERT INTO buku (KategoriID, Judul, Penulis, Penerbit, Tahun_Terbit) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pstmt = DBConnection.getConnection().prepareStatement(query);
        pstmt.setString(1, book.getKategoriID());
        pstmt.setString(2, book.getJudul());
        pstmt.setString(3, book.getPenulis());
        pstmt.setString(4, book.getPenerbit());
        pstmt.setString(5, book.getTahunTerbit());
        return pstmt.executeUpdate();
    }

    public int delete(int id) throws SQLException {
        query = "DELETE FROM buku WHERE id=?";
        PreparedStatement pstmt = DBConnection.getConnection().prepareStatement(query);
        pstmt.setInt(1, id);
        return pstmt.executeUpdate();
    }

    public ResultSet cari(Book book) throws SQLException {
        query = "SELECT * FROM buku WHERE ";
        Object[] arrB = book.toArray();
        boolean isNewSearch = false;

        // Membuat WHERE Clause query
        for (int i = arrB.length - 4; i < arrB.length; i++) {
            if (!arrB[i].equals("") && i > arrB.length - 4 && isNewSearch) {
                query += " AND ";
                isNewSearch = true;
            }

            if (!book.getJudul().equals("") && i == 2) {
                query += "judul LIKE ?";
                isNewSearch = true;
            }

            if (!book.getPenulis().equals("") && i == 3) {
                query += "penulis LIKE ?";
                isNewSearch = true;
            }

            if (!book.getPenerbit().equals("") && i == 4) {
                query += "penerbit LIKE ?";
                isNewSearch = true;
            }

            if (!book.getTahunTerbit().equals("") && i == 5) {
                query += "tahun_terbit LIKE ?";
                isNewSearch = true;
            }
        }

        // Array Penampung Sementara
        ArrayList<String> tempArr = new ArrayList();
        PreparedStatement pstmt = DBConnection.getConnection().prepareStatement(query);
        for (int i = arrB.length - 4; i < arrB.length; i++) {
            if (!arrB[i].equals("")) {
                tempArr.add((String) arrB[i]);
            }
        }
        // Set Prepared Statement
        for (int i = 1; i <= tempArr.size(); i++) {
            pstmt.setString(i, "%" + tempArr.get(i - 1) + "%");
        }
        return pstmt.executeQuery();
    }

    public ResultSet selectAll() throws SQLException {
        query = "SELECT * FROM buku";
        return DBConnection.getConnection().createStatement().executeQuery(query);
    }

    public int getMaxLength(String column) throws SQLException {
        query = "SELECT max(char_length(" + column + ")) FROM buku";
        ResultSet rs = DBConnection.getConnection().createStatement().executeQuery(query);
        if (rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }

    public ResultSet selectCategory(String id) throws SQLException {
        query = "SELECT * FROM Kategori_Buku WHERE id=?";
        PreparedStatement pstmt = DBConnection.getConnection().prepareStatement(query);
        pstmt.setString(1, id);
        return pstmt.executeQuery();
    }

    public Book selectBook(int id) throws SQLException {
        Book book = null;
        query = "SELECT * FROM buku WHERE id=?";
        PreparedStatement pstmt = DBConnection.getConnection().prepareStatement(query);
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            book = new Book(rs.getInt("ID"),
                    rs.getString("KategoriID"),
                    rs.getString("Judul"),
                    rs.getString("Penulis"),
                    rs.getString("Penerbit"),
                    rs.getString("Tahun_Terbit"));
        }
        return book;
    }

    public int update(Book book) throws SQLException {
        query = "UPDATE buku SET KategoriID=?, Judul=?, Penulis=?, Penerbit=?, Tahun_Terbit=? WHERE id=?";
        PreparedStatement pstmt = DBConnection.getConnection().prepareStatement(query);
        pstmt.setString(1, book.getKategoriID());
        pstmt.setString(2, book.getJudul());
        pstmt.setString(3, book.getPenulis());
        pstmt.setString(4, book.getPenerbit());
        pstmt.setString(5, book.getTahunTerbit());
        pstmt.setInt(6, book.getId());
        return pstmt.executeUpdate();
    }
}
