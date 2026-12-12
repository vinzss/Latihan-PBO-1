/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus2;

/**
 *
 * @author Calvin Juniando
 */
public class SegiTigaBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 2 - Abstract Class Segitiga (Oleh: Calvin Juniando) ===");
        System.out.println();

        SegiTiga siku = new SegitigaSiku(6, 8);
        System.out.println("1. Segitiga Siku-Siku (alas = 6, tinggi = 8)");
        System.out.println("---------------------------------------------");
        System.out.println("Luas     = " + siku.luas());
        System.out.println("Keliling = " + siku.keliling());
        System.out.println();

        SegiTiga samaKaki = new SegitigaSamaKaki(6, 4);
        System.out.println("2. Segitiga Sama Kaki (alas = 6, tinggi = 4)");
        System.out.println("---------------------------------------------");
        System.out.println("Luas     = " + samaKaki.luas());
        System.out.println("Keliling = " + samaKaki.keliling());
        System.out.println();

        SegiTiga samaSisi = new SegitigaSamaSisi(6);
        System.out.println("3. Segitiga Sama Sisi (sisi = 6)");
        System.out.println("---------------------------------------------");
        System.out.println("Luas     = " + (Math.round(samaSisi.luas() * 100.0) / 100.0));
        System.out.println("Keliling = " + samaSisi.keliling());
    }
}
