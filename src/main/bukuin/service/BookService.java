package main.bukuin.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import main.bukuin.entity.Book;
import main.bukuin.repository.BookRepository;
import main.bukuin.tablemaker.BookTable;
import main.bukuin.util.BookValidation;
import main.bukuin.util.Utils;

public class BookService {

    public void showAll(BookRepository bookRepository) {
        try {
            ResultSet rs = bookRepository.selectAll();
            List<Integer> CL = new ArrayList<>();
            CL.add(bookRepository.getMaxLength("ID"));
            CL.add(bookRepository.getMaxLength("KategoriID"));
            CL.add(bookRepository.getMaxLength("Judul"));
            CL.add(bookRepository.getMaxLength("Penulis"));
            CL.add(bookRepository.getMaxLength("Penerbit"));
            CL.add(bookRepository.getMaxLength("Tahun_Terbit"));
            BookTable bookTable = new BookTable(rs, CL);
            bookTable.display();
            System.out.print("Tekan Enter Untuk Kembali...");
        } catch (SQLException ex) {
            System.out.print(ex.getMessage() + "...");
        }
        Utils.pause();
    }

    public void create(BookRepository bookRepository) {
        Scanner scan = new Scanner(System.in);
        Book book = new Book();
        System.out.print("ID Kategori  : ");
        book.setKategoriID(scan.nextLine());
        System.out.print("Judul        : ");
        book.setJudul(scan.nextLine());
        System.out.print("Penulis      : ");
        book.setPenulis(scan.nextLine());
        System.out.print("Penerbit     : ");
        book.setPenerbit(scan.nextLine());
        System.out.print("Tahun Terbit : ");
        book.setTahunTerbit(scan.nextLine());
        try {
            if (BookValidation.isCategoryIDValid(book.getKategoriID())
                    && BookValidation.isTitleValid(book.getJudul())
                    && BookValidation.isAuthorValid(book.getPenulis())
                    && BookValidation.isPublisherValid(book.getPenerbit())
                    && BookValidation.isYearValid(book.getTahunTerbit())) {
                bookRepository.save(book);
                System.out.print("Berhasil Menambahkan Buku...");
            }
        } catch (Exception e) {
            System.out.print(e.getMessage() + "...");
        }
        Utils.pause();
    }

    public void update(BookRepository bookRepository) {
        try {
            Scanner scan = new Scanner(System.in);
            int id;
            boolean changed = false;
            System.out.print("Masukkan ID Buku Yang Akan Diupdate : ");
            id = scan.nextInt();
            scan.nextLine();
            String temp;
            Book book = bookRepository.selectBook(id);
            if (book != null) {
                Scanner strScan = new Scanner(System.in);
                System.out.println("Data Buku Awal");
                book.display();
                System.out.println("Tekan Enter Langsung Untuk SKIP");
                System.out.print("Kategori ID  : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    changed = true;
                    book.setKategoriID(temp);
                }
                System.out.print("Judul        : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    changed = true;
                    book.setJudul(temp);
                }
                System.out.print("Penulis      : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    changed = true;
                    book.setPenulis(temp);
                }
                System.out.print("Penerbit     : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    changed = true;
                    book.setPenerbit(temp);
                }
                System.out.print("Tahun Terbit : ");
                temp = strScan.nextLine();
                if (!"".equals(temp)) {
                    changed = true;
                    book.setTahunTerbit(temp);
                }
                if (changed == false) {
                    throw new Exception("Update Batal...");
                }
                if (BookValidation.isCategoryIDValid(book.getKategoriID())
                        && BookValidation.isTitleValid(book.getJudul())
                        && BookValidation.isAuthorValid(book.getPenulis())
                        && BookValidation.isPublisherValid(book.getPenerbit())
                        && BookValidation.isYearValid(book.getTahunTerbit())) {
                    bookRepository.update(book);
                    System.out.print("Berhasil Mengupdate Buku...");
                }
            } else {
                System.out.print("Buku Tidak Ditemukan!...");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.print("Masukkan Tidak Sesuai...");
            } else {
                System.out.print(ex.getMessage() + "...");
            }
        }
        Utils.pause();
    }

    public void delete(BookRepository bookRepository) {
        try {
            int id;
            Scanner intScanner = new Scanner(System.in);
            System.out.println("Masukkan ID Buku Yang Akan Dihapus");
            System.out.print("~ ");
            id = intScanner.nextInt();
            if (bookRepository.delete(id) == 1) {
                System.out.print("Berhasil Mengahapus Buku...");
            } else {
                System.out.print("ID Yang Dimasukkan Tidak Ditemukan...");
            }
        } catch (Exception ex) {
            if (ex instanceof InputMismatchException) {
                System.out.print("Masukkan Salah!...");
            } else {
                System.out.print(ex + "...");
            }
        }
        Utils.pause();
    }
}
