/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import java.sql.SQLException;
import java.util.Scanner;
import main.bukuin.util.UserValidation;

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
                    daftarBuku();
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
                    break;
                default:
                    System.out.println("Masukkan Salah!");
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
            }
        } while (!menu.equals("0"));
        super.showInfo();
    }

    @Override
    public void pinjamBuku() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void daftarBuku() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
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

}
