/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin;

import java.sql.ResultSet;
import main.bukuin.db.DBHelper;
import main.bukuin.system.Validation;
import main.bukuin.util.Library;

public class Bukuin {

    public static void main(String[] args) {
        try {
            System.out.println(Validation.email("alice@example.com"));
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
