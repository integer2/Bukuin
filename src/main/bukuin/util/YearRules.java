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
public class YearRules {
    public static String yearRegex = "\\d{4}";
    public static Pattern yearPattern = Pattern.compile(yearRegex);
}
