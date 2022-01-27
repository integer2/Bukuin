/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.util;

import java.util.regex.Pattern;

/**
 *
 * @author IchsanN
 */
public class Library {
    public static String emailRegex = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+(?:\\\\.[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+↵\\n\" +\n" +
"\")*@[a-zA-Z0-9-]+(?:\\\\.[a-zA-Z0-9-]+)*$";
    public static Pattern emailPattern = Pattern.compile(emailRegex);
}
