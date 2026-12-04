/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan5;

/**
 *
 * @author Calvin Juniando
 */
public class hewanBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 5 - Polymorphism Dinamis Hewan (Oleh: Calvin Juniando) ===");
        hewan kucing = new kucing();
        kucing.munculSuara();

        hewan burung = new burung();
        burung.munculSuara();
    }
}
