package main.bukuin.system;

import java.sql.SQLException;
import main.bukuin.entity.User;
import main.bukuin.exception.UserNotFoundException;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author IchsanN
 */
public interface LoginValidation {
    public boolean isUsernameValid(String username);
    public boolean isPasswordValid(String password);
    public boolean isAccountValid(User user) throws SQLException, UserNotFoundException;
}
