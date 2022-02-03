/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.exception;

/**
 *
 * @author IchsanN
 */
public class BookCategoryNotFoundException extends RuntimeException {
    @Override
    public String getMessage() {
        return "Kategori Buku Tidak Ditemukan!";
    }
}
