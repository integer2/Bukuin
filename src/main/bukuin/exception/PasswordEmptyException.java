/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.exception;

import java.sql.SQLFeatureNotSupportedException;

/**
 *
 * @author IchsanN
 */
public class PasswordEmptyException extends RuntimeException {
    @Override
    public String getMessage() {
        return "Password Tidak Boleh Kosong!";
    }
}
