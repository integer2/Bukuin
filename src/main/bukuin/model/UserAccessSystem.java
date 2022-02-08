/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import main.bukuin.entity.User;
import main.bukuin.repository.BookRepository;
import main.bukuin.repository.PeminjamanRepository;
import main.bukuin.repository.UserRepository;

/**
 *
 * @author IchsanN
 */
public abstract class UserAccessSystem extends User implements CustomerAccess {

    protected UserRepository userRepository;
    protected BookRepository bookRepository;
    protected PeminjamanRepository peminjamanRepository;

    public UserAccessSystem() {
        userRepository = new UserRepository();
        bookRepository = new BookRepository();
        peminjamanRepository = new PeminjamanRepository();
    }

    public UserAccessSystem(int UID, String nama, String email, String username, String password, int role) {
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

    public abstract void menu();

    public abstract void profile();
}
