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
public class Admin extends AbstractUser implements AdminAccess {

    public Admin() {
    }

    public Admin(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }

    @Override
    public void showAllTransaction() {

    }

    @Override
    public void menu() {
        System.out.println("1. Kelola Buku");
        System.out.println("2. Daftar Customer");
        System.out.println("3. Daftar Transaksi");
        System.out.println("4. Profile");
        System.out.println("5. Logout");
    }

    @Override
    public void profile() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void showAllCustomer() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void showAllBook() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void addNewBook() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void deleteBook() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void updateBook() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
