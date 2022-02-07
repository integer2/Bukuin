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
public abstract class AbstractUser extends User {

    public AbstractUser() {

    }

    public AbstractUser(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }

    public abstract void menu();

    public abstract void profile();
}
