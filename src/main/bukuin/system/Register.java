package main.bukuin.system;

import java.sql.SQLException;
import java.util.Scanner;
import main.bukuin.entity.User;
import main.bukuin.exception.EmailDuplicateException;
import main.bukuin.exception.EmailNotValidExcepetion;
import main.bukuin.exception.UserNotFoundException;
import main.bukuin.exception.UsernameDuplicateException;
import main.bukuin.repository.UserRepository;
import main.bukuin.util.validation.UserValidation;

public class Register implements RegisterValidation {

    private String nama, email, username, password;
    private final int RoleID = 3;
    private final UserRepository userRepository;
    private User user;
    private boolean valid = false;

    public Register() {
        userRepository = new UserRepository();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nama     : ");
        nama = scanner.nextLine();
        System.out.print("Email    : ");
        email = scanner.nextLine();
        System.out.print("Username : ");
        username = scanner.nextLine();
        System.out.print("Password : ");
        password = scanner.nextLine();
        try {
            if (isNameValid(nama) && isEmailValid(email)) {
                if(isEmailExist(email) && isUsernameExist(username)) {
                    userRepository.save(nama, email, username, password, RoleID);
                }
            }
        } catch (SQLException | EmailDuplicateException | UsernameDuplicateException e) {
            System.out.println(e.getMessage());
        }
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
    public boolean isAccountValid(User user) {
        return true;
    }

    @Override
    public boolean isEmailExist(String email) throws SQLException, EmailDuplicateException {
        return UserValidation.isEmailExist(email);
    }

    @Override
    public boolean isUsernameExist(String username) throws SQLException, UsernameDuplicateException {
        return UserValidation.isUsernameExist(username);
    }

}
