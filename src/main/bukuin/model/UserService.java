/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import java.sql.SQLException;
import java.util.Scanner;
import main.bukuin.entity.User;
import main.bukuin.repository.BookRepository;
import main.bukuin.repository.PeminjamanRepository;
import main.bukuin.repository.UserRepository;
import main.bukuin.util.UserValidation;

/**
 *
 * @author IchsanN
 */
public abstract class UserService extends User {

    protected UserRepository userRepository;
    protected BookRepository bookRepository;
    protected PeminjamanRepository peminjamanRepository;

    public UserService() {
        userRepository = new UserRepository();
        bookRepository = new BookRepository();
        peminjamanRepository = new PeminjamanRepository();
    }

    public UserService(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
        userRepository = new UserRepository();
        bookRepository = new BookRepository();
        peminjamanRepository = new PeminjamanRepository();
    }

    public void showInfo() {
        System.out.println("UID      : " + this.getUID());
        System.out.println("Nama     : " + this.getNama());
        System.out.println("Email    : " + this.getEmail());
        System.out.println("Username : " + this.getUsername());
        System.out.println("Password : " + this.getPassword());
    }

    public void updatePassword() {
        Scanner scan = new Scanner(System.in);
        String newPass, oldPass;
        System.out.println("Kosongkan Untuk Batal");
        System.out.print("Password Baru     : ");
        newPass = scan.nextLine();
        if (!"".equals(newPass)) {
            try {
                UserValidation.isPasswordValid(password);
                oldPass = this.getPassword();
                this.setPassword(newPass);
                if (userRepository.update(this) == 1) {
                    System.out.println("Update Berhasil");
                } else {
                    System.out.println("Update Gagal");
                    this.setPassword(oldPass);
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public void menu() {
        System.out.println("Halo " + this.username);
    }

    public abstract void profile();
}
