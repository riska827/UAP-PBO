/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uap_pbo;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class ManajerKeuangan {
    private static final String DEFAULT_DB_FILE = "data_keuangan.dat";
    private static final String DEFAULT_LOG_FILE = PencatatRiwayat.DEFAULT_LOG_FILE;

    private String namaAplikasi;
    private final String fileDatabase;
    private final String fileLog;
    private final DompetUtama dompetUtama;
    private ArrayList<ItemKeuangan> daftarItem;
    private HashMap<String, Pengguna> daftarPengguna;

    public ManajerKeuangan(String namaAplikasi) {
        this(namaAplikasi, DEFAULT_DB_FILE, DEFAULT_LOG_FILE);
    }

    public ManajerKeuangan(String namaAplikasi, String fileDatabase, String fileLog) {
        if (namaAplikasi == null || namaAplikasi.trim().length() < 3) {
            throw new IllegalArgumentException("Nama aplikasi minimal 3 karakter.");
        }
        this.namaAplikasi = namaAplikasi.trim();
        this.fileDatabase = fileDatabase;
        this.fileLog = fileLog;
        this.dompetUtama = new DompetUtama("Dompet Harian", "IDR");
        this.daftarItem = new ArrayList<>();
        this.daftarPengguna = new HashMap<>();
    }

    public String getNamaAplikasi() {
        return namaAplikasi;
    }

    public int getJumlahItem() {
        return daftarItem.size();
    }

    public int getJumlahPengguna() {
        return daftarPengguna.size();
    }

    public List<ItemKeuangan> getDaftarItem() {
        return Collections.unmodifiableList(daftarItem);
    }

    public List<Pengguna> getDaftarPengguna() {
        return Collections.unmodifiableList(new ArrayList<>(daftarPengguna.values()));
    }

    public void tambahItem(ItemKeuangan item) {
        if (item == null) {
            throw new IllegalArgumentException("Item keuangan tidak boleh null.");
        }
        daftarItem.add(item);
    }

    public void tambahPengguna(Pengguna pengguna) {
        if (pengguna == null) {
            throw new IllegalArgumentException("Pengguna tidak boleh null.");
        }
        if (daftarPengguna.containsKey(pengguna.getNim())) {
            throw new IllegalArgumentException("NIM " + pengguna.getNim() + " sudah terdaftar.");
        }
        daftarPengguna.put(pengguna.getNim(), pengguna);
    }

    public void hapusItem(int index) {
        if (index < 0 || index >= daftarItem.size()) {
            throw new IndexOutOfBoundsException("Indeks item tidak valid.");
        }
        daftarItem.remove(index);
    }

    public ItemKeuangan cariItemByJudul(String judul) throws CatatanTidakDitemukanException {
        if (judul == null || judul.isBlank()) {
            throw new CatatanTidakDitemukanException("Judul pencarian tidak boleh kosong.");
        }
        for (ItemKeuangan item : daftarItem) {
            if (item.getJudul().equalsIgnoreCase(judul.trim())) {
                return item;
            }
        }
        throw new CatatanTidakDitemukanException("Catatan '" + judul + "' tidak ditemukan.");
    }

    public double hitungTotalPengeluaran() {
        double total = 0;
        for (ItemKeuangan item : daftarItem) {
            total += item.hitungTotal();
        }
        return total;
    }

    public String catatTransaksiPengguna(String nim, int indexItem, LocalDate tanggal) throws IOException {
        Pengguna p = daftarPengguna.get(nim);
        if (p == null) {
            throw new IllegalArgumentException("NIM " + nim + " belum terdaftar.");
        }
        ItemKeuangan item = getDaftarItem().get(indexItem);
        return PencatatRiwayat.catatKeLog(p, item, tanggal, fileLog);
    }

    public void simpanKeFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileDatabase))) {
            oos.writeObject(daftarItem);
            oos.writeObject(daftarPengguna);
        } catch (Exception e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void muatDariFile() {
        File file = new File(fileDatabase);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            daftarItem = (ArrayList<ItemKeuangan>) ois.readObject();
            daftarPengguna = (HashMap<String, Pengguna>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }

    public String bacaRiwayatTeks() {
        File file = new File(fileLog);
        if (!file.exists()) {
            return "Belum ada riwayat tersimpan.";
        }
        StringBuilder sb = new StringBuilder();
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                sb.append(reader.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            return "Gagal membaca riwayat: " + e.getMessage();
        }
        return sb.toString();
    }
}
