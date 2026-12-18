/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
//subclass dari superClass/AbstractClass Komponen
public class komponenBeraksi extends komponen {
    public static void main(String[] args) {
        System.out.println("=== Latihan 1 - Abstract Class Komponen (Oleh: Calvin Juniando) ===");
        System.out.println();

        //create object dan instasiasi
        komponenBeraksi kue = new komponenBeraksi();
        kue.tampilkan();
        kue.bahan_bahan();
        kue.peralatan();
        kue.proses_Pembuatan();
    }

    @Override
    void bahan_bahan() {
        String bahan1 = "Tepung Terigu";
        String bahan2 = "Gula";
        String bahan3 = "Telur";
        System.out.println("=====Bahan-Bahan=====");
        System.out.println("1. " + bahan1);
        System.out.println("2. " + bahan2);
        System.out.println("3. " + bahan3);
    }

    @Override
    void peralatan() {
        String alat1 = "Oven";
        String alat2 = "Mixer";
        String alat3 = "Loyang";
        System.out.println("====Peralatan========");
        System.out.println("1. " + alat1);
        System.out.println("2. " + alat2);
        System.out.println("3. " + alat3);
    }

    @Override
    void proses_Pembuatan() {
        System.out.println("====Proses Pembuatan====");
        System.out.println("1. Aduk dan Campurkan Semua Bahan Pada Mixer");
        System.out.println("2. Kemudian Masukkan Pada Loyang");
        System.out.println("3. Oven Sampai Matang");
        System.out.println("4. Selesai");
    }
}
