/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main.bukuin.service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.bukuin.repository.PeminjamanRepository;
import main.bukuin.tablemaker.PeminjamanTable;
import main.bukuin.util.Utils;

/**
 *
 * @author IchsanN
 */
public class TransactionService {

    public void showAll(PeminjamanRepository peminjamanRepository) {
        try {
            ResultSet rs = peminjamanRepository.selectAll();
            List<Integer> CL = new ArrayList<>();
            CL.add(peminjamanRepository.getMaxLength("ID"));
            CL.add(peminjamanRepository.getMaxLength("UID"));
            CL.add(peminjamanRepository.getMaxLength("BukuID"));
            CL.add(peminjamanRepository.getMaxLength("Tanggal_Peminjaman"));
            CL.add(peminjamanRepository.getMaxLength("Tanggal_Berakhir"));
            CL.add(peminjamanRepository.getMaxLength("Status"));
            PeminjamanTable table = new PeminjamanTable(rs, CL);
            table.display();
            System.out.print("Tekan Enter Untuk Kembali...");
        } catch (SQLException e) {
            System.out.print(e.getMessage() + "...");
        }
        Utils.pause();
    }
}
