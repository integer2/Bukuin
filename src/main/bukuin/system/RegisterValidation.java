package main.bukuin.system;

public interface RegisterValidation extends LoginValidation {

    boolean isNameValid(String name);

    boolean isEmailValid(String email);

}
