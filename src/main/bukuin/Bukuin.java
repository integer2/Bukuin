/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin;

import main.bukuin.system.Validation;

public class Bukuin {

    public static void main(String[] args) {
        try {
            System.out.println(Validation.email("tester@bukuin.com"));
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
