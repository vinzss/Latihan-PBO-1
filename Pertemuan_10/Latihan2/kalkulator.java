/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
public class kalkulator {

    // 1. Overloading berdasarkan JUMLAH parameter
    public int tambah(int a, int b) {
        return a + b;
    }

    public int tambah(int a, int b, int c) {
        return a + b + c;
    }

    // 2. Overloading berdasarkan TIPE DATA parameter
    public double tambah(double a, double b) {
        return a + b;
    }

    // 3. Overloading berdasarkan URUTAN tipe parameter
    public void tampilkanInfo(String nama, int umur) {
        System.out.println("Nama: " + nama + ", Umur: " + umur);
    }

    public void tampilkanInfo(int umur, String nama) {
        System.out.println("Umur: " + umur + ", Nama: " + nama);
    }
}
