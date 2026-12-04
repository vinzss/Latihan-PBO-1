/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan4;

/**
 *
 * @author Calvin Juniando
 */
public class SepedaGunungBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 4 - Polymorphism Overriding Sepeda (Oleh: Calvin Juniando) ===");
        SepedaGunung sg = new SepedaGunung();

        sg.setGir(2); // Overriding
        System.out.println(sg.getGir());

        sg.setGir(3); // Overriding
        System.out.println(sg.getGir());
    }
}
