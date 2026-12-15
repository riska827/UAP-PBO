/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class PencatatRiwayat {
    public static final String DEFAULT_LOG_FILE = "riwayat_keuangan.txt";

    public static String catatKeLog(Pengguna pengguna, ItemKeuangan item,
            LocalDate tanggal, String pathLog) throws IOException {
        try (FileWriter writer = new FileWriter(pathLog, true)) {
            String baris = "[" + tanggal + "] " + pengguna.getNim() + " (" + pengguna.getNama() + ") -> "
                    + item.getRingkasan() + "\n";
            writer.write(baris);
        }
        return "Tercatat: " + item.getRingkasan();
    }
}
