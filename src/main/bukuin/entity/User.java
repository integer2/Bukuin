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
public abstract class User {
    protected String UID;
    protected String nama;
    protected String email;
    protected String username;
    protected String password;
    protected int role;
    
    public User() {
    }

    public User(String UID, String nama, String email, String username, String password, int role) {
        this.UID = UID;
        this.nama = nama;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUID() {
        return UID;
    }

    public void setUID(String UID) {
        this.UID = UID;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }
    
    public abstract void menu();
    
    public abstract void profile();
}
