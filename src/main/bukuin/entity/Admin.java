/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.entity;

/**
 *
 * @author IchsanN
 */
public class Admin extends User implements AdminAccess {

    public Admin(String UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }

    @Override
    public void showAllTransaction() {

    }

    @Override
    public void menu() {
        System.out.println("Admin");
    }

}
