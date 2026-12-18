/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Kasus2;

import java.util.ArrayList;

/**
 *
 * @author Calvin Juniando
 */
public class PenjualanBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 2 - Aplikasi Penjualan (Oleh: Calvin Juniando) ===");
        ArrayList<barang> daftarBarang = new ArrayList<>();
        int lastId = 0;
        int menu = 0;

        while (menu != 6) {
            System.out.println("\n=== MENU APLIKASI PENJUALAN ===");
            System.out.println("1. Input");
            System.out.println("2. View");
            System.out.println("3. Search");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Exit");
            System.out.print("Pilih menu [1-6]: ");
            menu = Integer.parseInt(barang.input.nextLine().trim());

            switch (menu) {
                case 1:
                    System.out.println("\n--- INPUT DATA BARANG ---");
                    barang b = new barang();
                    if (lastId == 0) {
                        b.setId();
                    } else {
                        b.setId(lastId);
                    }
                    lastId = b.getId();
                    b.setData();
                    daftarBarang.add(b);
                    System.out.println("Data berhasil ditambahkan (ID: " + b.getId() + ").");
                    break;

                case 2:
                    System.out.println("\n--- DATA BARANG ---");
                    if (daftarBarang.isEmpty()) {
                        System.out.println("Data masih kosong.");
                    } else {
                        for (barang item : daftarBarang) {
                            item.tampil();
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n--- CARI DATA BARANG ---");
                    System.out.print("Masukkan ID Barang yang dicari: ");
                    int cariId = Integer.parseInt(barang.input.nextLine().trim());
                    boolean ketemu = false;
                    for (barang item : daftarBarang) {
                        if (item.getId() == cariId) {
                            item.tampil();
                            ketemu = true;
                            break;
                        }
                    }
                    if (!ketemu) {
                        System.out.println("Data dengan ID " + cariId + " tidak ditemukan.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- UPDATE DATA BARANG ---");
                    System.out.print("Masukkan ID Barang yang akan diupdate: ");
                    int updateId = Integer.parseInt(barang.input.nextLine().trim());
                    boolean updated = false;
                    for (barang item : daftarBarang) {
                        if (item.getId() == updateId) {
                            item.setData();
                            System.out.println("Data dengan ID " + updateId + " berhasil diupdate.");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) {
                        System.out.println("Data dengan ID " + updateId + " tidak ditemukan.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- HAPUS DATA BARANG ---");
                    System.out.print("Masukkan ID Barang yang akan dihapus: ");
                    int deleteId = Integer.parseInt(barang.input.nextLine().trim());
                    boolean deleted = false;
                    for (int i = 0; i < daftarBarang.size(); i++) {
                        if (daftarBarang.get(i).getId() == deleteId) {
                            daftarBarang.remove(i);
                            System.out.println("Data dengan ID " + deleteId + " berhasil dihapus.");
                            deleted = true;
                            break;
                        }
                    }
                    if (!deleted) {
                        System.out.println("Data dengan ID " + deleteId + " tidak ditemukan.");
                    }
                    break;

                case 6:
                    System.out.println("Terima kasih telah menggunakan Aplikasi Penjualan.");
                    break;

                default:
                    System.out.println("Pilihan menu tidak valid!");
            }
        }
    }
}
