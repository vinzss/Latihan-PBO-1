/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus2;

/**
 *
 * @author Calvin Juniando
 */
public class hewan2Beraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 2 - Overriding Hewan2 (Oleh: Calvin Juniando) ===");
        hewan2 h = new herbifora();
        h.pemakan();

        hewan2 c = new carnivora();
        c.pemakan();

        hewan2 o = new Omnifora();
        o.pemakan();
    }
}
