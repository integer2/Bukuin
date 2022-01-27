/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.system;

import main.bukuin.exception.EmailDuplicateException;
import main.bukuin.exception.EmailEmptyException;
import main.bukuin.exception.EmailNotValidExcepetion;
import main.bukuin.exception.NameEmptyException;
import main.bukuin.exception.PasswordEmptyException;
import main.bukuin.exception.UsernameDuplicateException;
import main.bukuin.exception.UsernameEmptyException;
import main.bukuin.util.EmailRules;

public class Validation {

    public static boolean username(String username) throws UsernameEmptyException {
        if ("".equals(username)) {
            throw new UsernameEmptyException();
        }
        return true;
    }

    public static boolean password(String password) throws PasswordEmptyException {
        if ("".equals(password)) {
            throw new PasswordEmptyException();
        }
        return true;
    }

    public static boolean email(String email) throws EmailEmptyException, EmailNotValidExcepetion {
        if ("".equals(email)) {
            throw new EmailEmptyException();
        }
        if (!EmailRules.emailPattern.matcher(email).matches()) {
            throw new EmailNotValidExcepetion();
        }
        return true;
    }

    public static boolean name(String name) throws NameEmptyException {
        if ("".equals(name)) {
            throw new NameEmptyException();
        }
        return true;
    }
    
    public static boolean isUsernameExist(String username) throws UsernameDuplicateException {
        return true;
    }
    
    public static boolean isEmailExist(String email) throws EmailDuplicateException {
        return true;
    }
}
