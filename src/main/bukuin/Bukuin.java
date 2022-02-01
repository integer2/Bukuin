/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin;

import main.bukuin.db.DBConnection;
import main.bukuin.system.Login;
import main.bukuin.system.Register;

public class Bukuin {

    public static void main(String[] args) {
        if (DBConnection.isConnected()) {
            Register register = new Register();
//            do {
//                register.run();
//                System.out.println("");
//            } while (!register.isValid());
            Login login = new Login();
            do {
                login.run();
                System.out.println("");
            } while (!login.isValid());
            login.getUser().menu();
        }
    }
}
