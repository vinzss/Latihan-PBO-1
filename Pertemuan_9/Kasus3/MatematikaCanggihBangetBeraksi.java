/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Kasus3;

/**
 *
 * @author Calvin Juniando
 */
public class MatematikaCanggihBangetBeraksi {
    public static void main(String[] args) {
        MatematikaCanggihBanget mtk = new MatematikaCanggihBanget();

        System.out.println("=== Kasus 3 - Inheritance Matematika Lanjut (Oleh: Calvin Juniando) ===");
        System.out.println("Hasil Pertambahan      : " + mtk.pertambahan(20, 20));
        System.out.println("Hasil Perkalian        : " + mtk.perkalian(10, 5));
        System.out.println("Hasil Modulus          : " + mtk.modulus(10, 3));
        System.out.println("Hasil Pertambahan Tiga : " + mtk.pertambahanTiga(10, 20, 30));
    }
}
