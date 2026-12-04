/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Kasus 1 - Overriding Bangun Datar (Oleh: Calvin Juniando) ===");

        BangunDatar bangunDatar = new BangunDatar();

        Persegi persegi = new Persegi();
        persegi.sisi = 5;

        Lingkaran lingkaran = new Lingkaran();
        lingkaran.r = 7;

        PersegiPanjang persegiPanjang = new PersegiPanjang();
        persegiPanjang.panjang = 8;
        persegiPanjang.lebar = 4;

        Segitiga segitiga = new Segitiga();
        segitiga.alas = 6;
        segitiga.tinggi = 8;

        // Memanggil method luas dan keliling pada superclass
        bangunDatar.luas();
        bangunDatar.keliling();
        System.out.println();

        // Memanggil method hasil overriding pada masing-masing subclass
        System.out.println("--- Persegi (sisi = " + persegi.sisi + ") ---");
        persegi.luas();
        persegi.keliling();
        System.out.println();

        System.out.println("--- Lingkaran (r = " + lingkaran.r + ") ---");
        lingkaran.luas();
        lingkaran.keliling();
        System.out.println();

        System.out.println("--- Persegi Panjang (p = " + persegiPanjang.panjang + ", l = " + persegiPanjang.lebar + ") ---");
        persegiPanjang.luas();
        persegiPanjang.keliling();
        System.out.println();

        System.out.println("--- Segitiga (alas = " + segitiga.alas + ", tinggi = " + segitiga.tinggi + ") ---");
        segitiga.luas();
        segitiga.keliling();
    }
}
