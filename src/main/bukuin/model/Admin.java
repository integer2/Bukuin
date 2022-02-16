/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import main.bukuin.service.TransactionService;
import main.bukuin.service.UserService;
import main.bukuin.service.BookService;
import java.util.Scanner;
import main.bukuin.service.UserManagementService;

/**
 *
 * @author IchsanN
 */
public class Admin extends UserService implements AdminAccess {

    private final BookService bookService;
    private final TransactionService transactionService;
    private final UserManagementService userManagementService;

    public Admin() {
        this.transactionService = new TransactionService();
        this.bookService = new BookService();
        this.userManagementService = new UserManagementService();
    }

    public Admin(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
        this.transactionService = new TransactionService();
        this.bookService = new BookService();
        this.userManagementService = new UserManagementService();
    }

    @Override
    public void menu() {
        Scanner scan = new Scanner(System.in);
        String menu;
        String opsi;
        do {
            super.menu();
            System.out.println("1. Kelola Buku");
            System.out.println("2. Kelola Customer");
            System.out.println("3. Daftar Transaksi");
            System.out.println("4. Profile");
            System.out.println("0. Logout");
            System.out.print("Masukkan Pilihan : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    System.out.println("");
                    menuKelolaBuku();
                    System.out.println("");
                    break;
                case "2":
                    System.out.println("");
                    menuKelolaCustomer();
                    System.out.println("");
                    break;
                case "3":
                    System.out.println("");
                    showAllTransactions();
                    System.out.println("");
                    break;
                case "4":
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
        } while (!menu.equals("0"));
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
    public void showAllTransactions() {
        transactionService.showAll(peminjamanRepository);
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

    @Override
    public void showAllCustomers() {
        userManagementService.showAllCustomer(userRepository);
    }

    @Override
    public void addNewCustomer() {
        userManagementService.addCustomer(userRepository);
    }

    @Override
    public void deleteCustomer() {
        userManagementService.deleteCustomer(userRepository);
    }
}
