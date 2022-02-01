/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import main.bukuin.repository.UserRepository;

public class Owner extends User implements OwnerAccess {

    static UserRepository userRepository = new UserRepository();
    Scanner menuScan = new Scanner(System.in);

    public Owner() {
    }

    public Owner(String UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }

    @Override
    public void menu() {
        Scanner scan = new Scanner(System.in);
        String menu;
        do {
            System.out.println("1. Kelola Admin");
            System.out.println("2. Kelola Customer");
            System.out.println("3. Kelola Buku");
            System.out.println("4. Daftar Transaksi");
            System.out.println("5. Profile");
            System.out.println("6. Logout");
            System.out.print("Masukkan Pilihan (1-6) : ");
            menu = scan.nextLine();
            switch (menu) {
                case "1":
                    menuKelolaAdmin();
                    break;
                case "2":
                    menuKelolaCustomer();
                    break;
                case "3":
                    System.out.println("opsi");
                    break;
                case "4":
                    System.out.println("opsi");
                    break;
                case "5":
                    System.out.println("opsi");
                    break;
                case "6":
                    System.out.println("opsi");
                    break;
                default:
                    System.out.println("Masukkan Opsi 1 - 6");
            }
        } while (!"6".equals(menu));
    }

    public void menuKelolaAdmin() {
        String menu;
        do {
            System.out.println("1. Daftar Admin");
            System.out.println("2. Tambah Admin");
            System.out.println("3. Hapus Admin");
            System.out.println("0. Kembali");
            System.out.print("Masukkan Pilihan (1-3) : ");
            menu = menuScan.nextLine();
            switch (menu) {
                case "1":
                    showAllAdmin();
                    break;
                case "2":
                    addNewAdmin();
                    break;
                case "3":
                    deleteAdmin();
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Masukkan Opsi 1 - 4");
            }
        } while (!"0".equals(menu));
    }

    public void menuKelolaCustomer() {
        System.out.println("1. Daftar Customer");
        System.out.println("2. Tambah Customer");
        System.out.println("3. Hapus Customer");
    }

    public void daftarTransaksi() {
        this.showAllTransaction();
    }

    @Override
    public void addNewAdmin() {
        userRepository.addUser(2);
    }

    @Override
    public void deleteAdmin() {
        try {
            int uid;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan UID Admin Yang Akana Dihapus");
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
            int nameLen, emailLen, usernameLen, passwordLen;
            nameLen = userRepository.maxNamaLength();
            emailLen = userRepository.maxEmailLength();
            usernameLen = userRepository.maxUsernameLength();
            passwordLen = userRepository.maxPasswordLength();
            ResultSet rs = userRepository.selectAllAdmin();
            String format = "| %04d | %-" + nameLen + "s | %-" + emailLen + "s | %-" + usernameLen + "s | %-" + passwordLen + "s |%n";
            if (!rs.next()) {
                System.out.println("Tidak Ada Admin!");
            } else {
                rs.previous();
                for (int i = 0; i < nameLen + emailLen + usernameLen + passwordLen + 4 + 16; i++) {
                    System.out.print("-");
                }
                System.out.println("");
                while (rs.next()) {
                    System.out.format(format, rs.getInt("UID"), rs.getString("Nama"), rs.getString("Email"), rs.getString("Username"), rs.getString("Password"));
                }
                for (int i = 0; i < nameLen + emailLen + usernameLen + passwordLen + 4 + 16; i++) {
                    System.out.print("-");
                }
                System.out.println("");
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    @Override
    public void showAllCustomer() {
        try {
            ResultSet rs = userRepository.selectAllCustomer();
            while (rs.next()) {
                System.out.println(rs.getInt("UID"));
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    @Override
    public void addNewCustomer() {
        userRepository.addUser(3);
    }

    @Override
    public void deleteCustomer() {
        try {
            int uid;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan UID Customer Yang Akana Dihapus");
            System.out.print("~ ");
            uid = intScanner.nextInt();
            if (userRepository.deleteCustomer(uid) == 1) {
                System.out.println("Berhasil Mengahapus Customer");
            } else {
                System.out.println("UID Yang Dimasukkan Salah");
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

}
