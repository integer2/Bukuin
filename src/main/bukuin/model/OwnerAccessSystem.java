/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import main.bukuin.tablemaker.UserTable;

/**
 *
 * @author IchsanN
 */
public abstract class OwnerAccessSystem extends AdminAccessSystem implements OwnerAccess {

    public OwnerAccessSystem() {
    }

    public OwnerAccessSystem(int UID, String nama, String email, String username, String password, int role) {
        super(UID, nama, email, username, password, role);
    }
    
    @Override
    public void showAllAdmin() {
        try {
            List<Integer> CL = new ArrayList<>();
            CL.add(userRepository.getMaxLength("uid", "Admin"));
            CL.add(userRepository.getMaxLength("nama", "Admin"));
            CL.add(userRepository.getMaxLength("email", "Admin"));
            CL.add(userRepository.getMaxLength("username", "Admin"));
            CL.add(userRepository.getMaxLength("tanggal_dibuat", "Admin"));
            ResultSet rs = userRepository.selectAll("Admin");
            UserTable ut = new UserTable(rs, CL);
            ut.display();
        } catch (SQLException ex) {
            System.out.println(ex);
        }
    }

    @Override
    public void addNewAdmin() {
        if (userRepository.addUser(2)) {
            System.out.println("Admin Telah Ditambahkan");
        }
    }

    @Override
    public void deleteAdmin() {
        try {
            int uid;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan UID Admin Yang Akan Dihapus");
            System.out.print("~ ");
            uid = intScanner.nextInt();
            if (userRepository.deleteAdmin(uid) == 1) {
                System.out.println("Berhasil Mengahapus Admin");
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

    @Override
    public void addNewCustomer() {
        if (userRepository.addUser(3)) {
            System.out.println("Customer Telah Ditambahkan");
        }
    }

    @Override
    public void deleteCustomer() {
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
