/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class DashboardController {

    private ManajerKeuangan manajer;

    @FXML private Label lblJudulApp;
    @FXML private Label lblRingkasan;
    @FXML private RadioButton rbMakan;
    @FXML private RadioButton rbKuliah;
    @FXML private RadioButton rbHiburan;
    @FXML private TextField tfJudul;
    @FXML private TextField tfNominal;
    @FXML private TextField tfKeterangan;
    @FXML private DatePicker dpTanggal;
    @FXML private ListView<String> lvCatatan;
    @FXML private TextArea taRiwayat;

    @FXML
    public void initialize() {
        dpTanggal.setValue(LocalDate.now());
    }

    public void initData(ManajerKeuangan manajer) {
        this.manajer = manajer;
        lblJudulApp.setText(manajer.getNamaAplikasi());
        refreshTampilan();
    }

    @FXML
    private void handleTambahCatatan(ActionEvent event) {
        try {
            String judul = tfJudul.getText().trim();
            double nominal = Double.parseDouble(tfNominal.getText().trim());
            String ket = tfKeterangan.getText().trim();
            LocalDate tgl = dpTanggal.getValue() == null ? LocalDate.now() : dpTanggal.getValue();

            ItemKeuangan item;
            if (rbKuliah.isSelected()) {
                item = new KebutuhanKuliah(judul, nominal, ket);
            } else if (rbHiburan.isSelected()) {
                item = new Hiburan(judul, nominal, ket);
            } else {
                item = new MakanMinum(judul, nominal, ket);
            }
            item.setTanggal(tgl);

            manajer.tambahItem(item);
            if (!manajer.getDaftarPengguna().isEmpty()) {
                Pengguna utama = manajer.getDaftarPengguna().get(0);
                manajer.catatTransaksiPengguna(utama.getNim(), manajer.getJumlahItem() - 1, tgl);
            }

            tfJudul.clear();
            tfNominal.clear();
            tfKeterangan.clear();
            refreshTampilan();
        } catch (NumberFormatException e) {
            DialogHelper.tampilkanPesan(AlertType.ERROR, "Input Salah", "Nominal harus berupa angka.");
        } catch (IllegalArgumentException | IOException e) {
            DialogHelper.tampilkanPesan(AlertType.WARNING, "Validasi / Log", e.getMessage());
        }
    }

    @FXML
    private void handleHapusCatatan(ActionEvent event) {
        int idx = lvCatatan.getSelectionModel().getSelectedIndex();
        if (idx < 0) {
            DialogHelper.tampilkanPesan(AlertType.WARNING, "Belum Dipilih", "Pilih catatan yang ingin dihapus.");
            return;
        }
        if (DialogHelper.konfirmasi("Hapus Catatan", "Yakin ingin menghapus catatan ini?")) {
            manajer.hapusItem(idx);
            refreshTampilan();
        }
    }

    @FXML
    private void handleSimpan(ActionEvent event) {
        manajer.simpanKeFile();
        DialogHelper.tampilkanPesan(AlertType.INFORMATION, "Tersimpan", "Data berhasil disimpan ke file.");
    }

    private void refreshTampilan() {
        lvCatatan.getItems().clear();
        List<ItemKeuangan> items = manajer.getDaftarItem();
        for (int i = 0; i < items.size(); i++) {
            lvCatatan.getItems().add((i + 1) + ". " + items.get(i).getRingkasan());
        }
        taRiwayat.setText(manajer.bacaRiwayatTeks());
        lblRingkasan.setText("Jumlah Item: " + manajer.getJumlahItem()
                + " | Total Aktif: Rp" + String.format("%.0f", manajer.hitungTotalPengeluaran()));
    }
}
