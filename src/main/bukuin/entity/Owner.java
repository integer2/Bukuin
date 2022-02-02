/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import main.bukuin.repository.BookRepository;
import main.bukuin.repository.UserRepository;
import main.bukuin.tablemaker.BookTable;
import main.bukuin.tablemaker.UserTable;

public class Owner extends User implements OwnerAccess {

    static UserRepository userRepository = new UserRepository();
    static BookRepository bookRepository = new BookRepository();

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
            System.out.println("Halo " + this.username);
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
                    break;
                case "2":
                    System.out.println("");
                    menuKelolaCustomer();
                    break;
                case "3":
                    System.out.println("");
                    menuKelolaBuku();
                    break;
                case "4":
                    System.out.println("");
                    menuKelolaBuku();
                    break;
                case "5":
                    System.out.println("");
                    System.out.println("opsi");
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
                    System.out.println("");
                    break;
            }
            System.out.println("");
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
                    break;
                case "2":
                    System.out.println("");
                    addNewAdmin();
                    break;
                case "3":
                    System.out.println("");
                    deleteAdmin();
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
                    showAllCustomer();
                    break;
                case "2":
                    System.out.println("");
                    addNewCustomer();
                    break;
                case "3":
                    System.out.println("");
                    deleteCustomer();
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
            System.out.println("3. Hapus Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    showAllBook();
                    break;
                case "2":
                    System.out.println("");
                    addNewBook();
                    break;
                case "3":
                    System.out.println("");
                    deleteCustomer();
                    break;
                case "4":
                    System.out.println("");
                    updateBook();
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

    public void daftarTransaksi() {
        this.showAllTransaction();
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
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    @Override
    public void showAllTransaction() {

    }

    @Override
    public void profile() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void showAllAdmin() {
        try {
            List<Integer> CL = new ArrayList<>();
            CL.add(4);
            CL.add(userRepository.getMaxLength("nama", "Admin"));
            CL.add(userRepository.getMaxLength("email", "Admin"));
            CL.add(userRepository.getMaxLength("username", "Admin"));
            CL.add(userRepository.getMaxLength("password", "Admin"));
            CL.add(4);
            ResultSet rs = userRepository.selectAll("Admin");
            UserTable ut = new UserTable(rs, CL);
            ut.display();
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void showAllCustomer() {
        try {
            List<Integer> CL = new ArrayList<>();
            CL.add(4);
            CL.add(userRepository.getMaxLength("nama", "Customer"));
            CL.add(userRepository.getMaxLength("email", "Customer"));
            CL.add(userRepository.getMaxLength("username", "Customer"));
            CL.add(userRepository.getMaxLength("password", "Customer"));
            CL.add(4);
            ResultSet rs = userRepository.selectAll("Customer");
            UserTable ut = new UserTable(rs, CL);
            ut.display();
        } catch (Exception e) {
            System.out.println(e.getMessage());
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
            System.out.println(ex);
        }
    }

    @Override
    public void showAllBook() {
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
        
    }

    @Override
    public void deleteBook() {
        
    }

    @Override
    public void updateBook() {
        
    }

}
