/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import java.sql.SQLException;
import java.util.Scanner;

public class Owner extends OwnerAccessSystem {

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
                    showAllTransaction();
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
                    showAllCustomer();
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
                    showAllBook();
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
}
