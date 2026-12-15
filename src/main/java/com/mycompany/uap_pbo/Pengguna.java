/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

import java.io.Serializable;

public class Pengguna implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nim;
    private final String nama;
    private double saldoAwal;

    public Pengguna(String nim, String nama, double saldoAwal) {
        if (nim == null || !nim.matches("\\d{10}")) {
            throw new IllegalArgumentException("NIM harus tepat 10 digit angka.");
        }
        if (nama == null || nama.trim().length() < 3) {
            throw new IllegalArgumentException("Nama minimal 3 karakter.");
        }
        if (saldoAwal < 0) {
            throw new IllegalArgumentException("Saldo awal tidak boleh negatif.");
        }
        this.nim = nim.trim();
        this.nama = nama.trim();
        this.saldoAwal = saldoAwal;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getSaldoAwal() {
        return saldoAwal;
    }
}
