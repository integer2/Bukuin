package main.bukuin.system;

import java.sql.SQLException;
import java.util.Scanner;
import main.bukuin.model.Customer;
import main.bukuin.entity.User;
import main.bukuin.exception.EmailDuplicateException;
import main.bukuin.exception.UsernameDuplicateException;
import main.bukuin.repository.UserRepository;
import main.bukuin.util.UserValidation;

public class Register implements RegisterValidation {

    private final User user = new Customer();
    private final UserRepository userRepository;
    private boolean valid = false;

    public Register() {
        userRepository = new UserRepository();
    }

    public void run() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nama     : ");
            user.setNama(scanner.nextLine());
            System.out.print("Email    : ");
            user.setEmail(scanner.nextLine());
            System.out.print("Username : ");
            user.setUsername(scanner.nextLine());
            System.out.print("Password : ");
            user.setPassword(scanner.nextLine());
            user.setRole(3);
            if (isNameValid(user.getNama()) && isEmailValid(user.getEmail()) && isUsernameValid(user.getUsername()) && isPasswordValid(user.getPassword())) {
                if (isEmailExist(user.getEmail()) && isUsernameExist(user.getUsername())) {
                    userRepository.save(user);
                    valid = true;
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean isValid() {
        return valid;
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
    public boolean isPasswordValid(String password) throws Exception {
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
