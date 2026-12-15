/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class ItemKeuangan implements Serializable, BisaDihitung {
    private static final long serialVersionUID = 1L;
    private final String judul;
    private final double nominal;
    private LocalDate tanggal = LocalDate.now();
    private String catatan = "";
    private boolean aktif = true;

    public ItemKeuangan(String judul, double nominal) {
        if (judul == null || judul.trim().length() < 2) {
            throw new IllegalArgumentException("Judul item minimal 2 karakter.");
        }
        if (nominal <= 0) {
            throw new IllegalArgumentException("Nominal harus lebih dari 0.");
        }
        this.judul = judul.trim();
        this.nominal = nominal;
    }

    public String getJudul() {
        return judul;
    }

    public double getNominal() {
        return nominal;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        if (tanggal != null) {
            this.tanggal = tanggal;
        }
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan == null ? "" : catatan.trim();
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    public abstract String getKategoriLabel();

    @Override
    public double hitungTotal() {
        return aktif ? nominal : 0.0;
    }

    public String getRingkasan() {
        String status = aktif ? "Aktif" : "Batal";
        return "[" + getKategoriLabel() + "] " + judul + " - Rp"
                + String.format("%.0f", nominal) + " (" + tanggal + ") [" + status + "]";
    }
}
