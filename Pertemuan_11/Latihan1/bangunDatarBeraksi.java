/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
public class bangunDatarBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 1 - Abstract Class Bangun Datar (Oleh: Calvin Juniando) ===");
        System.out.println();

        //create object dan instasiasi ke class turunan lingkaran
        System.out.println("Lingkaran");
        lingkaran li = new lingkaran();
        li.jejari = 10;
        li.tampilHasil();

        //create object dan instasiasi ke class turunan PersegiPanjang
        System.out.println("Persegi Panjang");
        persegiPanjang pp = new persegiPanjang();
        pp.panjang = 10;
        pp.lebar = 5;
        pp.tampilHasil();

        //create object dan instasiasi ke class turunan Persegi
        System.out.println("Persegi");
        persegi p = new persegi();
        p.sisi = 7;
        p.tampilHasil();
    }
}
