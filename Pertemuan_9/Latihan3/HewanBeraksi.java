/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class HewanBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 3 - Inheritance Hewan (Oleh: Calvin Juniando) ===");
        Sapi sp1 = new Sapi();
        sp1.cetak();
        System.out.println("");
        Kambing kmb1 = new Kambing();
        kmb1.cetak();
        System.out.println("");
        Burung brg1 = new Burung();
        brg1.cetak();
        System.out.println("");
        Ayam aym1 = new Ayam();
        aym1.cetak();
        System.out.println("");
        Gurami grm1 = new Gurami();
        grm1.cetak();
        System.out.println("");
        Lele ll = new Lele();
        ll.cetak();
    }
}
