package main.bukuin.system;

import java.sql.SQLException;
import main.bukuin.entity.User;
import main.bukuin.exception.UserNotFoundException;

public interface LoginValidation {
    boolean isUsernameValid(String username);
    boolean isPasswordValid(String password);
    boolean isAccountValid(User user) throws SQLException, UserNotFoundException;
}
