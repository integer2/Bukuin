/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.model;

public interface AdminAccess {

    public void showAllTransactions();

    public void showAllCustomers();

    public void showAllBooks();

    public void addNewBook();

    public void deleteBook();

    public void updateBook();

    public void addNewCustomer();

    public void deleteCustomer();
}
