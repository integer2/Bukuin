/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.system;

import java.util.Scanner;
import main.bukuin.entity.User;
import main.bukuin.exception.UserNotFoundException;
import main.bukuin.repository.UserRepository;
import main.bukuin.util.UserValidation;

/**
 *
 * @author IchsanN
 */
public class ForgotAccount {

    private final UserRepository userRepository;

    public ForgotAccount() {
        userRepository = new UserRepository();
    }

    public void run() {
        Scanner scan = new Scanner(System.in);
        String email;
        try {
            System.out.println("Masukkan Email Yang Kamu Gunakan : ");
            System.out.print("~ ");
            email = scan.nextLine();
            UserValidation.isEmailValid(email);
            User user = userRepository.getUser(email);
            if (user == null) {
                throw new Exception("User Tidak Ditemukan!");
            }
            System.out.println("=================================");
            System.out.println("Akun Ditemukan");
            System.out.println("Username : " + user.getUsername());
            System.out.println("Password : " + user.getPassword());
            System.out.println("=================================");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.print("Tekan Enter Untuk Kembali...");
        scan.nextLine();
    }
}
