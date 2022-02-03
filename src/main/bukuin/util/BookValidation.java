/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.util;

import java.sql.SQLException;
import main.bukuin.exception.AuthorEmptyException;
import main.bukuin.exception.BookCategoryNotFoundException;
import main.bukuin.exception.PublisherEmptyException;
import main.bukuin.exception.TitleEmptyException;
import main.bukuin.exception.YearEmptyException;
import main.bukuin.exception.YearFormatException;
import main.bukuin.repository.BookRepository;

/**
 *
 * @author IchsanN
 */
public class BookValidation {

    static BookRepository bookRepository = new BookRepository();

    public static boolean isCategoryIDValid(String id) throws BookCategoryNotFoundException, SQLException {
        if (!bookRepository.selectCategory(id).next()) {
            throw new BookCategoryNotFoundException();
        }
        return true;
    }

    public static boolean isTitleValid(String title) throws TitleEmptyException {
        if ("".equals(title)) {
            throw new TitleEmptyException();
        }
        return true;
    }

    public static boolean isAuthorValid(String author) throws TitleEmptyException {
        if ("".equals(author)) {
            throw new AuthorEmptyException();
        }
        return true;
    }

    public static boolean isPublisherValid(String publisher) throws PublisherEmptyException {
        if ("".equals(publisher)) {
            throw new AuthorEmptyException();
        }
        return true;
    }

    public static boolean isYearValid(String year) throws YearEmptyException, YearFormatException {
        if ("".equals(year)) {
            throw new YearEmptyException();
        }
        if (!YearRules.yearPattern.matcher(year).matches()) {
            throw new YearFormatException();
        }
        return true;
    }

}
