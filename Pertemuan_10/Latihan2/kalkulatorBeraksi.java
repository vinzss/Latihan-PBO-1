/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
public class kalkulatorBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 2 - Polymorphism Overloading Kalkulator (Oleh: Calvin Juniando) ===");
        kalkulator calc = new kalkulator();

        // Memanggil method berdasarkan argumen yang dikirim
        System.out.println("Tambah 2 int    : " + calc.tambah(10, 20));
        System.out.println("Tambah 3 int    : " + calc.tambah(10, 20, 30));
        System.out.println("Tambah 2 double : " + calc.tambah(5.5, 4.5));

        calc.tampilkanInfo("Budi Santoso", 21);
        calc.tampilkanInfo(25, "Chelsea Wijaya");
    }
}
