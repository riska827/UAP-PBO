/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

/**
 * Pengujian unit & integrasi lapisan Model CampusWallet (jalankan dengan opsi VM -ea).
 */
public class ModelTest {
    public static void main(String[] args) {
        // TC-01: Pembuatan item valid
        MakanMinum makan = new MakanMinum("Nasi Padang", 18000, "Kantin Kampus");
        assert "Nasi Padang".equals(makan.getJudul()) : "Judul tidak sesuai";
        assert makan.hitungTotal() == 18000 : "Nominal awal harus 18000";

        // TC-02: Validasi nominal negatif / nol ditolak
        try {
            new KebutuhanKuliah("Fotokopi Modul", 0, "PBO");
            assert false : "Seharusnya melempar IllegalArgumentException";
        } catch (IllegalArgumentException e) {
            assert e.getMessage() != null;
        }

        // TC-03: List bersifat unmodifiable
        ManajerKeuangan mk = new ManajerKeuangan("CampusWallet", "test_wallet.dat", "test_wallet_log.txt");
        mk.tambahItem(makan);
        List<ItemKeuangan> readOnly = mk.getDaftarItem();
        try {
            readOnly.clear();
            assert false : "List seharusnya read-only";
        } catch (UnsupportedOperationException e) {
            assert mk.getJumlahItem() == 1;
        }

        // TC-04: Integrasi simpan/muat file & catat log
        String dbFile = "test_campuswallet.dat";
        String logFile = "test_campuswallet.txt";
        try {
            ManajerKeuangan simpan = new ManajerKeuangan("CampusWallet", dbFile, logFile);
            simpan.tambahPengguna(new Pengguna("2517051006", "Riska Febriani", 250000));
            simpan.tambahItem(new Hiburan("Nonton Bioskop", 45000, "Film"));
            simpan.catatTransaksiPengguna("2517051006", 0, LocalDate.now());
            simpan.simpanKeFile();

            ManajerKeuangan muat = new ManajerKeuangan("CampusWallet", dbFile, logFile);
            muat.muatDariFile();
            assert muat.getJumlahItem() == 1 : "Item gagal dimuat";
            assert muat.getJumlahPengguna() == 1 : "Pengguna gagal dimuat";
            assert muat.bacaRiwayatTeks().contains("Nonton Bioskop") : "Log tidak tercatat";
            System.out.println("SEMUA TEST CAMPUSWALLET BERHASIL!");
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            new File(dbFile).delete();
            new File(logFile).delete();
        }
    }
}
