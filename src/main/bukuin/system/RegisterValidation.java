package main.bukuin.system;

import java.sql.SQLException;
import main.bukuin.exception.EmailDuplicateException;
import main.bukuin.exception.UsernameDuplicateException;

public interface RegisterValidation extends LoginValidation {

    boolean isNameValid(String name);

    boolean isEmailValid(String email);

    boolean isEmailExist(String email) throws SQLException, EmailDuplicateException;

    boolean isUsernameExist(String username) throws SQLException, UsernameDuplicateException;
}
