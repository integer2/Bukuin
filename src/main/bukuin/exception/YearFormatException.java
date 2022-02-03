/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.exception;

public class YearFormatException extends RuntimeException{
    @Override
    public String getMessage() {
        return "Format Tahun Tidak Valid Gunakan YYYY";
    }
}
