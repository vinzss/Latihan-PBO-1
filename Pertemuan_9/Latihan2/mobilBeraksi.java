/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
public class mobilBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 2 - Inheritance Mobil (Oleh: Calvin Juniando) ===");
        System.out.println("Pabrikan Honda");
        System.out.println("----------------------------------");
        // create Object dan Instansiasi ke class anakan/honda
        honda h = new honda();
        h.tampilkan();

        System.out.println();
        System.out.println("Pabrikan Toyota");
        System.out.println("----------------------------------");
        // create Object dan Instansiasi ke class anakan/toyota
        toyota t = new toyota();
        t.tampilkan();
    }
}
