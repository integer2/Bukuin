/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.system;

import main.bukuin.util.Validation;
import java.sql.SQLException;
import java.util.Scanner;
import main.bukuin.entity.User;
import main.bukuin.exception.UserNotFoundException;
import main.bukuin.repository.UserRepository;

public final class LoginSession implements LoginValidation {

    private String username;
    private String password;
    private boolean valid = false;
    private UserRepository userRepository = new UserRepository();
    private User user;

    public LoginSession() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Username : ");
        username = scanner.nextLine();
        System.out.print("Password : ");
        password = scanner.nextLine();
        try {
            user = userRepository.select(username, password);
            isValid();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean isValid() throws SQLException {
        if(this.isUsernameValid(username) && this.isPasswordValid(password) && this.isAccountValid(user)) {
            valid = true;
        }
        return valid;
    }

    @Override
    public boolean isUsernameValid(String username) {
        return Validation.username(username);
    }

    @Override
    public boolean isPasswordValid(String password) {
        return Validation.password(password);
    }

    @Override
    public boolean isAccountValid(User user) throws SQLException, UserNotFoundException {
        if(user == null) {
            throw new UserNotFoundException();
        }
        return true;
    }
}
