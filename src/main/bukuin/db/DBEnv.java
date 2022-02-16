/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.db;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author IchsanN
 */
public class DBEnv {

    // Database Default
    public static String URL = "jdbc:mysql://localhost:3306/bukuin_db";
    public static String USER = "root";
    public static String PASSWORD = "";

    public static void build() {
        File file = new File("dbenv.txt");
        if (file.exists()) {
            try {
                Scanner readScanner = new Scanner(file);
                String data;
                String[] arr;
                while (readScanner.hasNextLine()) {
                    data = readScanner.nextLine();
                    arr = data.split("=", 2);
                    switch (arr[0]) {
                        case "URL":
                            URL = arr[1];
                            break;
                        case "USER":
                            USER = arr[1];
                            break;
                        case "PASSWORD":
                            PASSWORD = arr[1];
                            break;
                    }
                }
            } catch (FileNotFoundException ex) {
                System.out.println("File \"dbenv.txt\" Tidak Ditemukan!");
            }
        }
    }
}
