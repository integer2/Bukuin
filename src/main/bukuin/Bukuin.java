/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin;

import java.util.Scanner;
import main.bukuin.db.DBConnection;
import main.bukuin.db.DBEnv;
import main.bukuin.system.ForgotAccount;
import main.bukuin.system.Login;
import main.bukuin.system.LoginSession;
import main.bukuin.system.Register;

public class Bukuin {

    public static void main(String[] args) {
        DBEnv.build();
        if (DBConnection.isConnected()) {
            String menu;
            Register register = new Register();
            Login login = new Login();
            ForgotAccount forgotAccount = new ForgotAccount();
            LoginSession loginSession;
            do {
                Scanner scan = new Scanner(System.in);
                System.out.println("1. Login");
                System.out.println("2. Register");
                System.out.println("3. Lupa Username Atau Password");
                System.out.println("0. Keluar");
                System.out.print("Masukkan Pilihan : ");
                menu = scan.nextLine();
                switch (menu) {
                    case "1":
                        System.out.println("");
                        login.run();
                        if (login.isValid()) {
                            System.out.println("");
                            loginSession = new LoginSession(login.getUser());
                            loginSession.run();
                        }
                        System.out.println("");
                        break;
                    case "2":
                        System.out.println("");
                        register.run();
                        System.out.println("");
                        break;
                    case "3":
                        System.out.println("");
                        forgotAccount.run();
                        System.out.println("");
                        break;
                    case "0":
                        break;
                    default:
                        System.out.println("Masukkan Salah!");
                        System.out.println("");
                        break;
                }
            } while (!"0".equals(menu));
        }
    }
}
