/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.system;

import main.bukuin.entity.User;
import main.bukuin.service.UserService;

/**
 *
 * @author IchsanN
 */
public class LoginSession {
    private final UserService user;
    
    public LoginSession(User user) {
        this.user = (UserService) user;
    }
    public void run() {
        user.menu();
    }
}
