/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus1;

import java.util.Scanner;

/**
 *
 * @author Calvin Juniando
 */
public class ManusiaBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 1 - Hitung Berat Badan Ideal (Oleh: Calvin Juniando) ===");
        System.out.println();

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Tinggi Badan (cm)        : ");
        double tb = input.nextDouble();

        System.out.print("Masukkan Jenis Kelamin (L/P)      : ");
        String jk = input.next();

        Manusia m;
        if (jk.equalsIgnoreCase("L") || jk.equalsIgnoreCase("Laki-laki")) {
            m = new Laki_laki(tb);
            System.out.println("--------------------------------------------------");
            System.out.println("Jenis Kelamin    : Laki-Laki");
            System.out.println("Tinggi Badan     : " + m.getTB() + " cm");
            System.out.println("Berat Badan Ideal: " + m.HtgBBI() + " kg");
        } else if (jk.equalsIgnoreCase("P") || jk.equalsIgnoreCase("Perempuan")) {
            m = new Perempuan(tb);
            System.out.println("--------------------------------------------------");
            System.out.println("Jenis Kelamin    : Perempuan");
            System.out.println("Tinggi Badan     : " + m.getTB() + " cm");
            System.out.println("Berat Badan Ideal: " + m.HtgBBI() + " kg");
        } else {
            System.out.println("Jenis kelamin tidak valid! Gunakan L atau P.");
        }

        input.close();
    }
}
