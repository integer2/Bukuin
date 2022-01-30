/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin;

import java.sql.SQLException;
import main.bukuin.db.DBConnection;
import main.bukuin.entity.User;
import main.bukuin.repository.UserRepository;
import main.bukuin.system.LoginSession;

public class Bukuin {

    public static void main(String[] args) {
        try {
            LoginSession loginSession = new LoginSession();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
