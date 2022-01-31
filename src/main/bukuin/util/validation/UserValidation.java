/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.util.validation;

import java.sql.SQLException;
import main.bukuin.entity.User;
import main.bukuin.exception.EmailDuplicateException;
import main.bukuin.exception.EmailEmptyException;
import main.bukuin.exception.EmailNotValidExcepetion;
import main.bukuin.exception.NameEmptyException;
import main.bukuin.exception.PasswordEmptyException;
import main.bukuin.exception.UserNotFoundException;
import main.bukuin.exception.UsernameDuplicateException;
import main.bukuin.exception.UsernameEmptyException;
import main.bukuin.util.EmailRules;

public class UserValidation {

    public static boolean isUsernameValid(String username) throws UsernameEmptyException {
        if ("".equals(username)) {
            throw new UsernameEmptyException();
        }
        return true;
    }

    public static boolean isPasswordValid(String password) throws PasswordEmptyException {
        if ("".equals(password)) {
            throw new PasswordEmptyException();
        }
        return true;
    }

    public static boolean isEmailValid(String email) throws EmailEmptyException, EmailNotValidExcepetion {
        if ("".equals(email)) {
            throw new EmailEmptyException();
        }
        if (!EmailRules.emailPattern.matcher(email).matches()) {
            throw new EmailNotValidExcepetion();
        }
        return true;
    }

    public static boolean isNameValid(String name) throws NameEmptyException {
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

    public static boolean isAccountValid(User user) throws UserNotFoundException, SQLException {
        if (user == null) {
            throw new UserNotFoundException();
        }
        return true;
    }
}
