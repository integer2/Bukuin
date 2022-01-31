package main.bukuin.system;

import java.sql.SQLException;
import main.bukuin.entity.User;
import main.bukuin.exception.UserNotFoundException;
import main.bukuin.util.validation.UserValidation;

public class Register implements RegisterValidation{

    public Register() {
        
    }

    @Override
    public boolean isNameValid(String name) {
        return UserValidation.isNameValid(name);
    }

    @Override
    public boolean isEmailValid(String email) {
        return UserValidation.isEmailValid(email);
    }

    @Override
    public boolean isUsernameValid(String username) {
        return UserValidation.isUsernameValid(username);
    }

    @Override
    public boolean isPasswordValid(String password) {
        return UserValidation.isPasswordValid(password);
    }

    @Override
    public boolean isAccountValid(User user) throws SQLException, UserNotFoundException {
        return true;
    }
    
}
