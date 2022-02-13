/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.entity;

import java.util.ArrayList;

/**
 *
 * @author IchsanN
 */
public class Book {

    private int id;
    private String kategoriID;
    private String judul;
    private String penulis;
    private String penerbit;
    private String tahunTerbit;

    public Book() {
    }

    public Book(int id, String kategoriID, String judul, String penulis, String penerbit, String tahunTerbit) {
        this.id = id;
        this.kategoriID = kategoriID;
        this.judul = judul;
        this.penulis = penulis;
        this.penerbit = penerbit;
        this.tahunTerbit = tahunTerbit;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKategoriID() {
        return kategoriID;
    }

    public void setKategoriID(String kategoriID) {
        this.kategoriID = kategoriID;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getTahunTerbit() {
        return tahunTerbit;
    }

    public void setTahunTerbit(String tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }

    public void display() {
        System.out.println("=========================================");
        System.out.println("ID          : " + id);
        System.out.println("Kategori ID : " + kategoriID);
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Penerbit    : " + penerbit);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("=========================================");
    }

    public Object[] toArray() {
        return new Object[]{id, kategoriID, judul, penulis, penerbit, tahunTerbit};
    }
}
