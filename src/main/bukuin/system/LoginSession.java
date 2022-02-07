/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.system;

import main.bukuin.entity.User;
import main.bukuin.model.AbstractUser;

/**
 *
 * @author IchsanN
 */
public class LoginSession {
    private AbstractUser aUser;
    
    public LoginSession(User user) {
        aUser = (AbstractUser) user;
    }
    public void run() {
        aUser.menu();
    }
}
