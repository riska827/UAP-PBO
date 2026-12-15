/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

public class Hiburan extends ItemKeuangan implements BisaDibatalkan {
    private static final long serialVersionUID = 1L;
    private final String jenisHiburan;

    public Hiburan(String judul, double nominal, String jenisHiburan) {
        super(judul, nominal);
        if (jenisHiburan == null || jenisHiburan.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis hiburan wajib diisi.");
        }
        this.jenisHiburan = jenisHiburan.trim();
    }

    public String getJenisHiburan() {
        return jenisHiburan;
    }

    @Override
    public String getKategoriLabel() {
        return "Hiburan";
    }

    @Override
    public String getRingkasan() {
        return super.getRingkasan() + " - " + jenisHiburan;
    }

    @Override
    public void batalkanTransaksi() {
        setAktif(false);
    }
}
