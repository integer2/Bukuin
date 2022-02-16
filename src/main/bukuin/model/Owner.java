/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import service.TransactionService;
import service.UserService;
import service.BookService;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import main.bukuin.tablemaker.UserTable;
import main.bukuin.util.Utils;

public class Owner extends UserService implements OwnerAccess, AdminAccess {

    private final BookService bookService;
    private final TransactionService transactionService;

    public Owner() {
        this.bookService = new BookService();
        this.transactionService = new TransactionService();
    }

    public Owner(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
        this.bookService = new BookService();
        this.transactionService = new TransactionService();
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
            System.out.print("Tekan Enter Untuk Kembali...");
        } catch (SQLException ex) {
            System.out.print(ex + "...");
        }
        Utils.pause();
    }

    @Override
    public void addNewAdmin() {
        System.out.println("Tambah Admin");
        if (userRepository.addUser(2)) {
            System.out.print("Admin Telah Ditambahkan...");
        }
        Utils.pause();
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
                System.out.print("Berhasil Mengahapus Admin...");
            } else {
                System.out.print("UID Yang Dimasukkan Salah...");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.print("Masukkan Tidak Sesuai...");
            } else {
                System.out.print(ex.getMessage() + "...");
            }
        }
        Utils.pause();
    }

    @Override
    public void addNewCustomer() {
        System.out.println("Tambah Customer");
        if (userRepository.addUser(3)) {
            System.out.print("Customer Telah Ditambahkan...");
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
        transactionService.showAll(peminjamanRepository);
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
            System.out.print("Tekan Enter Untuk Kembali...");
        } catch (Exception e) {
            System.out.print(e.getMessage() + "...");
        }
        Utils.pause();
    }

    @Override
    public void showAllBooks() {
        bookService.showAll(bookRepository);
    }

    @Override
    public void addNewBook() {
        bookService.create(bookRepository);
    }

    @Override
    public void deleteBook() {
        bookService.delete(bookRepository);
    }

    @Override
    public void updateBook() {
        bookService.update(bookRepository);
    }
}
