/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
public class polymorphism {
    static int tambah(int var1, int var2) {
        return var1 + var2;
    }

    static int tambah(int var1, int var2, int var3) {
        return var1 + var2 + var3;
    }

    static String tambah(String var1, String var2) {
        return var1 + " tambah " + var2;
    }

    public static void main(String args[]) {
        System.out.println("=== Latihan 1 - Polymorphism Overloading (Oleh: Calvin Juniando) ===");
        System.out.println(tambah(1, 2));
        System.out.println(tambah(5, 4, 3));
        System.out.println(tambah("satu", "dua"));
    }
}
