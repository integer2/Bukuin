package main.bukuin.model;

import java.sql.ResultSet;

public interface CustomerAccess {
    public void daftarPinjaman();
    public void pinjamBuku();
    public void kembalikanPinjaman();
    public void daftarBuku(ResultSet rs);
    public ResultSet cariBuku();
    public void updateNama();
    public void updateEmail();
    public void updateUsername();
    public void updatePassword();
}
