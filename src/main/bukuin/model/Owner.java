/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import main.bukuin.entity.Book;
import main.bukuin.tablemaker.BookTable;
import main.bukuin.tablemaker.PeminjamanTable;
import main.bukuin.tablemaker.UserTable;
import main.bukuin.util.BookValidation;

public class Owner extends UserService implements OwnerAccess, AdminAccess {

    public Owner() {
    }

    public Owner(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }

    @Override
    public void menu() {
        Scanner scan = new Scanner(System.in);
        String menu;
        String opsi;
        do {
            super.menu();
            System.out.println("1. Kelola Admin");
            System.out.println("2. Kelola Customer");
            System.out.println("3. Kelola Buku");
            System.out.println("4. Daftar Transaksi");
            System.out.println("5. Profile");
            System.out.println("0. Logout");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    menuKelolaAdmin();
                    System.out.println("");
                    break;
                case "2":
                    System.out.println("");
                    menuKelolaCustomer();
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    menuKelolaBuku();
                    System.out.println("");
                    break;
                case "4":
                    System.out.println("");
                    showAllTransactions();
                    System.out.println("");
                    break;
                case "5":
                    System.out.println("");
                    profile();
                    System.out.println("");
                    break;
                case "0":
                    System.out.print("Apakah Anda Yakin Ingin \"Logout\" ? (Y/N) : ");
                    opsi = scan.nextLine();
                    if ("y".equalsIgnoreCase(opsi)) {
                        menu = "0";
                    } else {
                        menu = "";
                    }
                    break;
                default:
                    System.out.println("Masukkan Salah!");
                    break;
            }
        } while (!"0".equals(menu));
    }

    public void menuKelolaAdmin() {
        Scanner scan = new Scanner(System.in);
        String menu;
        do {
            System.out.println("1. Daftar Admin");
            System.out.println("2. Tambah Admin");
            System.out.println("3. Hapus Admin");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    showAllAdmin();
                    System.out.println("");
                    break;
                case "2":
                    System.out.println("");
                    addNewAdmin();
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    deleteAdmin();
                    System.out.println("");
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Masukkan Salah");
                    System.out.println("");
                    break;
            }
        } while (!"0".equals(menu));
    }

    public void menuKelolaCustomer() {
        Scanner scan = new Scanner(System.in);
        String menu;
        do {
            System.out.println("1. Daftar Customer");
            System.out.println("2. Tambah Customer");
            System.out.println("3. Hapus Customer");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    showAllCustomers();
                    System.out.println("");
                    break;
                case "2":
                    System.out.println("");
                    addNewCustomer();
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    deleteCustomer();
                    System.out.println("");
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Masukkan Salah!");
                    System.out.println("");
                    break;
            }
        } while (!"0".equals(menu));
    }

    public void menuKelolaBuku() {
        Scanner scan = new Scanner(System.in);
        String menu;
        do {
            System.out.println("1. Daftar Buku");
            System.out.println("2. Tambah Buku");
            System.out.println("3. Update Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    showAllBooks();
                    System.out.println("");
                    break;
                case "2":
                    System.out.println("");
                    addNewBook();
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    updateBook();
                    System.out.println("");
                    break;
                case "4":
                    System.out.println("");
                    deleteBook();
                    System.out.println("");
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Masukkan Salah!");
                    System.out.println("");
                    break;
            }
        } while (!"0".equals(menu));
    }

    @Override
    public void profile() {
        Scanner scan = new Scanner(System.in);
        String menu;
        do {
            this.showInfo();
            System.out.println("1. Ubah Password");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    updatePassword();
                    System.out.println("");
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Masukkan Salah!");
                    System.out.println("");
                    break;
            }
        } while (!menu.equals("0"));
    }

    @Override
    public void showAllAdmin() {
        try {
            List<Integer> CL = new ArrayList<>();
            CL.add(userRepository.getMaxLength("uid", "Admin"));
            CL.add(userRepository.getMaxLength("nama", "Admin"));
            CL.add(userRepository.getMaxLength("email", "Admin"));
            CL.add(userRepository.getMaxLength("username", "Admin"));
            CL.add(userRepository.getMaxLength("password", "Admin"));
            CL.add(userRepository.getMaxLength("tanggal_dibuat", "Admin"));
            ResultSet rs = userRepository.selectAll("Admin");
            UserTable ut = new UserTable(rs, CL);
            ut.display();
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void addNewAdmin() {
        if (userRepository.addUser(2)) {
            System.out.println("Admin Telah Ditambahkan");
        }
    }

    @Override
    public void deleteAdmin() {
        try {
            int uid;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan UID Admin Yang Akan Dihapus");
            System.out.print("~ ");
            uid = intScanner.nextInt();
            if (userRepository.deleteAdmin(uid) == 1) {
                System.out.println("Berhasil Mengahapus Admin");
            } else {
                System.out.println("UID Yang Dimasukkan Salah");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.println("Masukkan Tidak Sesuai");
            } else {
                System.out.println(ex.getMessage());
            }
        }
    }

    @Override
    public void addNewCustomer() {
        if (userRepository.addUser(3)) {
            System.out.println("Customer Telah Ditambahkan");
        }
    }

    @Override
    public void deleteCustomer() {
        try {
            int uid;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan UID Customer Yang Akan Dihapus");
            System.out.print("~ ");
            uid = intScanner.nextInt();
            if (userRepository.deleteCustomer(uid) == 1) {
                System.out.println("Berhasil Mengahapus Customer");
            } else {
                System.out.println("UID Yang Dimasukkan Salah");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.println("Masukkan Tidak Sesuai");
            } else {
                System.out.println(ex.getMessage());
            }
        }
    }

    @Override
    public void showAllTransactions() {
        try {
            ResultSet rs = peminjamanRepository.selectAll();
            List<Integer> CL = new ArrayList<>();
            CL.add(peminjamanRepository.getMaxLength("ID"));
            CL.add(peminjamanRepository.getMaxLength("UID"));
            CL.add(peminjamanRepository.getMaxLength("BukuID"));
            CL.add(peminjamanRepository.getMaxLength("Tanggal_Peminjaman"));
            CL.add(peminjamanRepository.getMaxLength("Tanggal_Berakhir"));
            CL.add(peminjamanRepository.getMaxLength("Status"));
            PeminjamanTable table = new PeminjamanTable(rs, CL);
            table.display();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void showAllCustomers() {
        try {
            List<Integer> CL = new ArrayList<>();
            CL.add(userRepository.getMaxLength("uid", "Customer"));
            CL.add(userRepository.getMaxLength("nama", "Customer"));
            CL.add(userRepository.getMaxLength("email", "Customer"));
            CL.add(userRepository.getMaxLength("username", "Customer"));
            CL.add(userRepository.getMaxLength("password", "Customer"));
            CL.add(userRepository.getMaxLength("tanggal_dibuat", "Customer"));
            ResultSet rs = userRepository.selectAll("Customer");
            UserTable ut = new UserTable(rs, CL);
            ut.display();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void showAllBooks() {
        try {
            ResultSet rs = bookRepository.selectAll();
            List<Integer> CL = new ArrayList<>();
            CL.add(bookRepository.getMaxLength("ID"));
            CL.add(bookRepository.getMaxLength("KategoriID"));
            CL.add(bookRepository.getMaxLength("Judul"));
            CL.add(bookRepository.getMaxLength("Penulis"));
            CL.add(bookRepository.getMaxLength("Penerbit"));
            CL.add(bookRepository.getMaxLength("Tahun_Terbit"));
            BookTable bookTable = new BookTable(rs, CL);
            bookTable.display();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    @Override
    public void addNewBook() {
        Scanner scan = new Scanner(System.in);
        Book book = new Book();
        System.out.print("ID Kategori  : ");
        book.setKategoriID(scan.nextLine());
        System.out.print("Judul        : ");
        book.setJudul(scan.nextLine());
        System.out.print("Penulis      : ");
        book.setPenulis(scan.nextLine());
        System.out.print("Penerbit     : ");
        book.setPenerbit(scan.nextLine());
        System.out.print("Tahun Terbit : ");
        book.setTahunTerbit(scan.nextLine());
        try {
            if (BookValidation.isCategoryIDValid(book.getKategoriID())
                    && BookValidation.isTitleValid(book.getJudul())
                    && BookValidation.isAuthorValid(book.getPenulis())
                    && BookValidation.isPublisherValid(book.getPenerbit())
                    && BookValidation.isYearValid(book.getTahunTerbit())) {
                bookRepository.save(book);
                System.out.println("Berhasil Menambahkan Buku");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deleteBook() {
        try {
            int id;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan ID Buku Yang Akan Dihapus");
            System.out.print("~ ");
            id = intScanner.nextInt();
            if (bookRepository.delete(id) == 1) {
                System.out.println("Berhasil Mengahapus Buku");
            } else {
                System.out.println("ID Yang Dimasukkan Tidak Ditemukan");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.println("Masukkan Salah!");
            } else {
                System.out.println(ex);
            }
        }
    }

    @Override
    public void updateBook() {
        try {
            Scanner scan = new Scanner(System.in);
            int id;
            System.out.print("Masukkan ID Buku Yang Akan Diupdate : ");
            id = scan.nextInt();
            String temp;
            Book book = bookRepository.selectBook(id);
            if (book != null) {
                Scanner strScan = new Scanner(System.in);
                System.out.println("Data Buku Awal");
                book.display();
                System.out.println("Tekan Enter Langsung Untuk SKIP");
                System.out.print("Kategori ID  : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    book.setKategoriID(temp);
                }
                System.out.print("Judul        : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    book.setJudul(temp);
                }
                System.out.print("Penulis      : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    book.setPenulis(temp);
                }
                System.out.print("Penerbit     : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    book.setPenerbit(temp);
                }
                System.out.print("Tahun Terbit : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    book.setTahunTerbit(temp);
                }
                if (BookValidation.isCategoryIDValid(book.getKategoriID())
                        && BookValidation.isTitleValid(book.getJudul())
                        && BookValidation.isAuthorValid(book.getPenulis())
                        && BookValidation.isPublisherValid(book.getPenerbit())
                        && BookValidation.isYearValid(book.getTahunTerbit())) {
                    bookRepository.update(book);
                    System.out.println("Berhasil Mengupdate Buku");
                }
            } else {
                System.out.println("Buku Tidak Ditemukan!");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.println("Masukkan Tidak Sesuai");
            } else {
                System.out.println(ex.getMessage());
            }
        }
    }
}
