/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.entity;

/**
 *
 * @author IchsanN
 */
public interface OwnerAccess extends AdminAccess {
    void showAllAdmin();
    void addNewAdmin();
    void deleteAdmin();
    void addNewCustomer();
    void deleteCustomer();
}
