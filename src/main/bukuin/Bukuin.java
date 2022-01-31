/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin;

import main.bukuin.db.DBConnection;
import main.bukuin.system.LoginSession;

public class Bukuin {

    public static void main(String[] args) {
        if (DBConnection.isConnected()) {
            try {
                LoginSession loginSession = new LoginSession();
                do {
                    loginSession.login();
                    System.out.println("");
                } while (!loginSession.isValid());
                loginSession.getUser().menu();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
