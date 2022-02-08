/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.system;

import main.bukuin.entity.User;
import main.bukuin.model.UserAccessSystem;

/**
 *
 * @author IchsanN
 */
public class LoginSession {
    private UserAccessSystem user;
    
    public LoginSession(User user) {
        this.user = (UserAccessSystem) user;
    }
    public void run() {
        user.menu();
    }
}
