/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.system;

import main.bukuin.util.UserValidation;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import main.bukuin.entity.User;
import main.bukuin.exception.PasswordEmptyException;
import main.bukuin.exception.UserNotFoundException;
import main.bukuin.exception.UsernameEmptyException;
import main.bukuin.repository.UserRepository;

public final class Login implements LoginValidation {

    private String username;
    private String password;
    private boolean valid = false;
    private final UserRepository userRepository;
    private User user;

    public Login() {
        userRepository = new UserRepository();
    }

    public void run() {
        try {
            Scanner scanner = new Scanner(System.in);
            setValid(false);
            System.out.print("Username : ");
            username = scanner.nextLine();
            System.out.print("Password : ");
            password = scanner.nextLine();
            if (isUsernameValid(username) && isPasswordValid(password) && isAccountValid(user = userRepository.selectAccount(username, password))) {
                setValid(true);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public boolean isValid() {
        return valid;
    }

    public User getUser() {
        return this.user;
    }

    @Override
    public boolean isUsernameValid(String username) throws UsernameEmptyException {
        return UserValidation.isUsernameValid(username);
    }

    @Override
    public boolean isPasswordValid(String password) throws PasswordEmptyException, Exception {
        return UserValidation.isPasswordValid(password);
    }

    @Override
    public boolean isAccountValid(User user) throws SQLException, UserNotFoundException {
        return UserValidation.isAccountValid(user);
    }
}
