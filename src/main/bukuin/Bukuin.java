/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import main.bukuin.db.DBConnection;
import main.bukuin.entity.Book;
import main.bukuin.entity.Owner;
import main.bukuin.repository.BookRepository;
import main.bukuin.repository.PeminjamanRepository;
import main.bukuin.system.Login;
import main.bukuin.system.Register;
import main.bukuin.tablemaker.PeminjamanTable;

public class Bukuin {

    public static void main(String[] args) throws SQLException {
        if (DBConnection.isConnected()) {
            String menu;
            Register register = new Register();
            Login login = new Login();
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
                            login.getUser().menu();
                        }
                        break;
                    case "2":
                        System.out.println("");
                        register.run();
                        break;
                    case "3":
                        break;
                    case "0":
                        break;
                    default:
                        System.out.println("Masukkan Salah!");
                }
                System.out.println("");
            } while (!"0".equals(menu));
        }
    }
}
