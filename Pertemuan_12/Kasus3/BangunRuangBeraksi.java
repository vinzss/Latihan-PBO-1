/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Kasus3;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author Calvin Juniando
 */
public class BangunRuangBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 3 - Interface Bangun Ruang (Oleh: Calvin Juniando) ===");
        Scanner input = new Scanner(System.in);
        int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("\n=== APLIKASI BANGUN RUANG ===");
            System.out.println("1. Kubus");
            System.out.println("2. Balok");
            System.out.println("3. Tabung");
            System.out.println("0. Keluar");
            System.out.print("Pilih bangun ruang [0/1/2/3]: ");
            pilihan = input.nextInt();

            BangunRuang br = null;

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan Sisi Kubus       : ");
                    double sisi = input.nextDouble();
                    br = new kubus(sisi);
                    break;
                case 2:
                    System.out.print("Masukkan Panjang Balok    : ");
                    double p = input.nextDouble();
                    System.out.print("Masukkan Lebar Balok      : ");
                    double l = input.nextDouble();
                    System.out.print("Masukkan Tinggi Balok     : ");
                    double tBalok = input.nextDouble();
                    br = new balok(p, l, tBalok);
                    break;
                case 3:
                    System.out.print("Masukkan Jari-jari Tabung : ");
                    double r = input.nextDouble();
                    System.out.print("Masukkan Tinggi Tabung    : ");
                    double tTabung = input.nextDouble();
                    br = new Tabung(r, tTabung);
                    break;
                case 0:
                    System.out.println("Keluar dari aplikasi.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

            if (br != null) {
                System.out.println("\n--- HASIL PERHITUNGAN ---");
                System.out.println("Volume         : " + String.format(Locale.US, "%.2f", br.hitungLuas()));
                System.out.println("Luas Permukaan : " + String.format(Locale.US, "%.2f", br.hitungLuasPermukaan()));
            }
        }

        input.close();
    }
}
