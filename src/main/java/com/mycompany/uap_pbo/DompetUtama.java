/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

import java.io.Serializable;

public class DompetUtama implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String namaDompet;
    private final String mataUang;

    public DompetUtama(String namaDompet, String mataUang) {
        this.namaDompet = namaDompet;
        this.mataUang = mataUang;
    }

    public void infoDompet() {
        System.out.println("Dompet: " + namaDompet + " (" + mataUang + ")");
    }
}

