/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
public class makhlukHidupBeraksi {
    public void cekMakhlukHidup(makhlukHidup mHidup) {
        mHidup.berdiri();
        mHidup.oksigen();
    }

    public static void main(String[] args) {
        System.out.println("=== Latihan 2 - Abstract Class Makhluk Hidup (Oleh: Calvin Juniando) ===");
        System.out.println();

        makhlukHidupBeraksi tMakhlukHidup = new makhlukHidupBeraksi();

        tMakhlukHidup.cekMakhlukHidup(new manusia("Dua Kaki"));

        System.out.println("----------------------------------------");
        tMakhlukHidup.cekMakhlukHidup(new hewan("Empat Kaki", "Dua Kaki"));

        System.out.println("----------------------------------------");
        tMakhlukHidup.cekMakhlukHidup(new tumbuhan("Akar"));
    }
}
