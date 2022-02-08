/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import main.bukuin.entity.User;

/**
 *
 * @author IchsanN
 */
public class Customer extends UserAccessSystem {

    public Customer() {
    }

    public Customer(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }

    @Override
    public void menu() {
        System.out.println("1. Daftar Buku");
        System.out.println("2. Pinjam Buku");
        System.out.println("3. Profil");
        System.out.println("4. Logout");
    }

    @Override
    public void profile() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
