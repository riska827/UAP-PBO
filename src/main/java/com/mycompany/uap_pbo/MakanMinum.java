/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

public class MakanMinum extends ItemKeuangan implements BisaDibatalkan {
    private static final long serialVersionUID = 1L;
    private final String tempat;

    public MakanMinum(String judul, double nominal, String tempat) {
        super(judul, nominal);
        if (tempat == null || tempat.trim().isEmpty()) {
            throw new IllegalArgumentException("Tempat makan/minum wajib diisi.");
        }
        this.tempat = tempat.trim();
    }

    public String getTempat() {
        return tempat;
    }

    @Override
    public String getKategoriLabel() {
        return "Makan & Minum";
    }

    @Override
    public String getRingkasan() {
        return super.getRingkasan() + " @ " + tempat;
    }

    @Override
    public void batalkanTransaksi() {
        setAktif(false);
    }
}
