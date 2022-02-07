/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

import java.sql.SQLException;

/**
 *
 * @author IchsanN
 */
public interface AdminAccess {
    public void showAllTransaction();
    public void showAllCustomer();
    public void showAllBook();
    public void addNewBook();
    public void deleteBook();
    public void updateBook();
}
