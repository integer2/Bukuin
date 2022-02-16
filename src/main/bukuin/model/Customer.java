/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import main.bukuin.service.UserService;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import main.bukuin.entity.Book;
import main.bukuin.exception.BookNotFoundException;
import main.bukuin.tablemaker.BookTable;
import main.bukuin.tablemaker.PinjamanBukuTable;
import main.bukuin.util.UserValidation;
import main.bukuin.util.Utils;

/**
 *
 * @author IchsanN
 */
public class Customer extends UserService implements CustomerAccess {

    public Customer() {
    }

    public Customer(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }

    @Override
    public void menu() {
        Scanner scan = new Scanner(System.in);
        String menu;
        do {
            super.menu();
            System.out.println("1. Daftar Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Profil");
            System.out.println("0. Logout");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    daftarPinjaman();
                    System.out.print("Tekan Enter Untuk Kembali...");
                    Utils.pause();
                    System.out.println("");
                    break;
                case "2":
                    System.out.println("");
                    pinjamBuku();
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    profile();
                    System.out.println("");
                    break;
                case "0":
                    System.out.print("Apakah Anda Yakin Ingin \"Logout\" ? (Y/N) : ");
                    String opsi = scan.nextLine();
                    if ("y".equalsIgnoreCase(opsi)) {
                        menu = "0";
                    } else {
                        menu = "";
                    }
                    break;
                default:
                    System.out.println("Masukkan Salah!");
                    System.out.println("");
                    break;
            }
        } while (!menu.equals("0"));
    }

    @Override
    public void profile() {
        Scanner scan = new Scanner(System.in);
        String menu;
        do {
            this.showInfo();
            System.out.println("========================");
            System.out.println("1. Ubah Nama");
            System.out.println("2. Ubah Email");
            System.out.println("3. Ubah Username");
            System.out.println("4. Ubah Password");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    updateNama();
                    System.out.println("");
                    break;
                case "2":
                    System.out.println("");
                    updateEmail();
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    updateUsername();
                    System.out.println("");
                    break;
                case "4":
                    System.out.println("");
                    updatePassword();
                    System.out.println("");
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Masukkan Salah");
                    System.out.println("");
            }
        } while (!menu.equals("0"));
    }

    @Override
    public void pinjamBuku() {
        Scanner scan = new Scanner(System.in);
        ResultSet setBuku = null;
        String menu;
        do {
            daftarBuku(setBuku);
            System.out.println("1. Tampilkan Semua Buku");
            System.out.println("2. Cari Buku");
            System.out.println("3. Pinjam");
            System.out.println("4. Kembalikan Pinjaman");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1": {
                    try {
                        setBuku = bookRepository.selectAll();
                    } catch (SQLException ex) {
                        System.out.println(ex.getMessage());
                    }
                    System.out.println("");
                }
                break;
                case "2":
                    System.out.println("");
                    setBuku = cariBuku();
                    if (setBuku == null) {
                        System.out.println("========================");
                        System.out.print("Buku Tidak Ditemukan...");
                        scan.nextLine();
                    }
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    pinjam();
                    System.out.println("");
                    break;
                case "4":
                    System.out.println("");
                    kembalikanPinjaman();
                    System.out.println("");
                case "0":
                    break;
                default:
                    System.out.println("Masukkan Salah");
                    System.out.println("");
                    break;
            }
        } while (!menu.equals("0"));
    }

    public void pinjam() {
        Scanner scan = new Scanner(System.in);
        int idBuku;
        String opsi;
        int lamaHari;
        Book book;
        try {
            if (peminjamanRepository.peminjamanCount(this) >= 3) {
                throw new Exception("Maksimal Peminjaman 3 Buku");
            }
            System.out.print("Masukkan ID Buku : ");
            idBuku = scan.nextInt();
            scan.nextLine();
            System.out.println("");
            System.out.println("Buku Yang Akan Dipinjam ");
            book = bookRepository.selectBook(idBuku);
            if (book == null) {
                throw new BookNotFoundException();
            }
            book.display();
            System.out.print("Anda Akan Meminjam Buku Ini (Y/N) ? ");
            opsi = scan.nextLine();
            if (opsi.equalsIgnoreCase("Y")) {
                System.out.print("Berapa Hari Anda Akan Meminjam ? ");
                lamaHari = scan.nextInt();
                scan.nextLine();
                if (lamaHari < 1 || lamaHari > 7) {
                    throw new Exception("Lama Peminjaman Hanya 1 - 7 Hari");
                }
                if (peminjamanRepository.pinjam(this, book, lamaHari) == 1) {
                    System.out.print("Berhasil Meminjam Buku...");
                }
            } else if (opsi.equalsIgnoreCase("N")) {
                System.out.print("Batal...");
            } else {
                System.out.print("Masukkan Salah, Coba Lagi...");
            }
        } catch (Exception e) {
            if(e instanceof NumberFormatException) {
                System.out.println("Batal...");
            }
            if (e instanceof InputMismatchException) {
                System.out.print("Masukkan Salah, Coba Lagi...");
            } else {
                System.out.print(e.getMessage() + "...");
            }
        }
        Utils.pause();
    }

    @Override
    public void kembalikanPinjaman() {
        try {
            Scanner scan = new Scanner(System.in);
            Book book = new Book();
            daftarPinjaman();
            System.out.println("Kembalikan Buku - Kosongkan Untuk Batal");
            System.out.print("ID Buku : ");
            book.setId(Integer.parseInt(scan.nextLine()));
            if (peminjamanRepository.kembalikanPinjaman(this, book) == 1) {
                System.out.print("Buku Dikembalikan...");
            } else {
                System.out.print("ID Buku Tidak Sesuai...");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.print("Masukkan Salah...");
            }
            System.out.print(ex.getMessage() + "...");
        }
        Utils.pause();
    }

    @Override
    public void daftarPinjaman() {
        Scanner scan = new Scanner(System.in);
        try {
            ResultSet setBuku = peminjamanRepository.selectPeminjaman(this);
            if (setBuku.next()) {
                setBuku.beforeFirst();
                List<Integer> CL = new ArrayList<>();
                CL.add(bookRepository.getMaxLength("ID"));
                CL.add(bookRepository.getMaxLength("Judul"));
                CL.add(bookRepository.getMaxLength("Penulis"));
                CL.add(bookRepository.getMaxLength("Penerbit"));
                CL.add(bookRepository.getMaxLength("Tahun_Terbit"));
                CL.add(peminjamanRepository.getMaxLength("tanggal_berakhir"));
                PinjamanBukuTable table = new PinjamanBukuTable(setBuku, CL);
                System.out.println("Buku Yang Dipinjam Kamu, Iya Kamu.");
                table.display();
            } else {
                System.out.println("Belum Ada Buku Yang Dipinjam Saat Ini...");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void daftarBuku(ResultSet setBuku) {
        if (setBuku != null) {
            try {
                if (setBuku.next()) {
                    setBuku.beforeFirst();
                    List<Integer> CL = new ArrayList<>();
                    CL.add(bookRepository.getMaxLength("ID"));
                    CL.add(bookRepository.getMaxLength("KategoriID"));
                    CL.add(bookRepository.getMaxLength("Judul"));
                    CL.add(bookRepository.getMaxLength("Penulis"));
                    CL.add(bookRepository.getMaxLength("Penerbit"));
                    CL.add(bookRepository.getMaxLength("Tahun_Terbit"));
                    BookTable bookTable = new BookTable(setBuku, CL);
                    bookTable.display();
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public ResultSet cariBuku() {
        Scanner scan = new Scanner(System.in);
        Book book = new Book();
        boolean cancel = true; // trigger batal
        System.out.println("Kosongkan Untuk SKIP");
        System.out.print("Judul        : ");
        book.setJudul(scan.nextLine());
        System.out.print("Penulis      : ");
        book.setPenulis(scan.nextLine());
        System.out.print("Penerbit     : ");
        book.setPenerbit(scan.nextLine());
        System.out.print("Tahun Terbit : ");
        book.setTahunTerbit(scan.nextLine());

        Object[] tempArr = book.toArray();

        for (int i = tempArr.length - 4; i < tempArr.length; i++) {
            if (!tempArr[i].equals("")) {
                cancel = false;
                break;
            }
        }
        try {
            if (cancel) {
                return null;
            }
            return bookRepository.cari(book);
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        return null;
    }

    @Override
    public void updateNama() {
        Scanner scan = new Scanner(System.in);
        String newNama, oldNama;
        System.out.println("Kosongkan Untuk Batal");
        System.out.print("Nama Baru     : ");
        newNama = scan.nextLine();
        if (!"".equals(newNama)) {
            try {
                oldNama = this.getNama();
                this.setNama(newNama);
                if (userRepository.update(this) == 1) {
                    System.out.println("Update Berhasil");
                } else {
                    System.out.println("Update Gagal");
                    this.setNama(oldNama);
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    @Override
    public void updateEmail() {
        Scanner scan = new Scanner(System.in);
        String newEmail, oldEmail;
        System.out.println("Kosongkan Untuk Batal");
        System.out.print("Email Baru     : ");
        newEmail = scan.nextLine();
        if (!"".equals(newEmail)) {
            try {
                UserValidation.isEmailValid(newEmail);
                UserValidation.isEmailExist(newEmail);
                oldEmail = this.getEmail();
                this.setEmail(newEmail);
                if (userRepository.update(this) == 1) {
                    System.out.println("Update Berhasil");
                } else {
                    System.out.println("Update Gagal");
                    this.setEmail(oldEmail);
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    @Override
    public void updateUsername() {
        Scanner scan = new Scanner(System.in);
        String newUsername, oldUsername;
        System.out.println("Kosongkan Untuk Batal");
        System.out.print("Username Baru     : ");
        newUsername = scan.nextLine();
        if (!"".equals(newUsername)) {
            try {
                UserValidation.isUsernameValid(newUsername);
                UserValidation.isUsernameExist(newUsername);
                oldUsername = this.getUsername();
                this.setUsername(newUsername);
                if (userRepository.update(this) == 1) {
                    System.out.println("Update Berhasil");
                } else {
                    System.out.println("Update Gagal");
                    this.setUsername(oldUsername);
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    @Override
    public void updatePassword() {
        super.updatePassword();
    }
}
