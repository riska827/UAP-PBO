/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

public class KebutuhanKuliah extends ItemKeuangan {
    private static final long serialVersionUID = 1L;
    private final String mataKuliah;

    public KebutuhanKuliah(String judul, double nominal, String mataKuliah) {
        super(judul, nominal);
        if (mataKuliah == null || mataKuliah.trim().isEmpty()) {
            throw new IllegalArgumentException("Mata kuliah wajib diisi.");
        }
        this.mataKuliah = mataKuliah.trim();
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    @Override
    public String getKategoriLabel() {
        return "Kebutuhan Kuliah";
    }

    @Override
    public String getRingkasan() {
        return super.getRingkasan() + " (" + mataKuliah + ")";
    }
}
