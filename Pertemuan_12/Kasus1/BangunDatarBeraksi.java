/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class BangunDatarBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 1 - Abstract Class & Interface Bangun Datar (Oleh: Calvin Juniando) ===");
        System.out.println();

        Lingkaran l = new Lingkaran();
        l.jejari = 19;
        l.tampilHasil();

        PersegiPanjang pp = new PersegiPanjang();
        pp.panjang = 10;
        pp.lebar = 5;
        pp.tampilHasil();

        Segitiga s = new Segitiga();
        s.alas = 8;
        s.tinggi = 10;
        s.tampilHasil();
    }
}
