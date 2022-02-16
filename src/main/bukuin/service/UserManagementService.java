/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import main.bukuin.repository.UserRepository;
import main.bukuin.tablemaker.UserTable;
import main.bukuin.util.Utils;

/**
 *
 * @author IchsanN
 */
public class UserManagementService {

    public void showAllAdmin(UserRepository userRepository) {
        try {
            List<Integer> CL = new ArrayList<>();
            CL.add(userRepository.getMaxLength("uid", "Admin"));
            CL.add(userRepository.getMaxLength("nama", "Admin"));
            CL.add(userRepository.getMaxLength("email", "Admin"));
            CL.add(userRepository.getMaxLength("username", "Admin"));
            CL.add(userRepository.getMaxLength("password", "Admin"));
            CL.add(userRepository.getMaxLength("tanggal_dibuat", "Admin"));
            ResultSet rs = userRepository.selectAll("Admin");
            UserTable ut = new UserTable(rs, CL);
            ut.display();
            System.out.print("Tekan Enter Untuk Kembali...");
        } catch (SQLException ex) {
            System.out.print(ex + "...");
        }
        Utils.pause();
    }

    public void addAdmin(UserRepository userRepository) {
        System.out.println("Tambah Admin");
        if (userRepository.addUser(2)) {
            System.out.print("Admin Telah Ditambahkan...");
        }
        Utils.pause();
    }

    public void deleteAdmin(UserRepository userRepository) {
        try {
            int uid;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan UID Admin Yang Akan Dihapus");
            System.out.print("~ ");
            uid = intScanner.nextInt();
            if (userRepository.deleteAdmin(uid) == 1) {
                System.out.print("Berhasil Mengahapus Admin...");
            } else {
                System.out.print("UID Yang Dimasukkan Salah...");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.print("Masukkan Tidak Sesuai...");
            } else {
                System.out.print(ex.getMessage() + "...");
            }
        }
        Utils.pause();
    }

    public void showAllCustomer(UserRepository userRepository) {
        try {
            List<Integer> CL = new ArrayList<>();
            CL.add(userRepository.getMaxLength("uid", "Customer"));
            CL.add(userRepository.getMaxLength("nama", "Customer"));
            CL.add(userRepository.getMaxLength("email", "Customer"));
            CL.add(userRepository.getMaxLength("username", "Customer"));
            CL.add(userRepository.getMaxLength("password", "Customer"));
            CL.add(userRepository.getMaxLength("tanggal_dibuat", "Customer"));
            ResultSet rs = userRepository.selectAll("Customer");
            UserTable ut = new UserTable(rs, CL);
            ut.display();
            System.out.print("Tekan Enter Untuk Kembali...");
        } catch (Exception e) {
            System.out.print(e.getMessage() + "...");
        }
        Utils.pause();
    }
    
    public void addCustomer(UserRepository userRepository) {
        System.out.println("Tambah Customer");
        if (userRepository.addUser(3)) {
            System.out.print("Customer Telah Ditambahkan...");
        }
        Utils.pause();
    }

    public void deleteCustomer(UserRepository userRepository) {
        try {
            int uid;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan UID Customer Yang Akan Dihapus");
            System.out.print("~ ");
            uid = intScanner.nextInt();
            if (userRepository.deleteCustomer(uid) == 1) {
                System.out.println("Berhasil Mengahapus Customer");
            } else {
                System.out.println("UID Yang Dimasukkan Salah");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.println("Masukkan Tidak Sesuai");
            } else {
                System.out.println(ex.getMessage());
            }
        }
    }
}
