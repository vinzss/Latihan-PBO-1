/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class SistemPembayaranBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 3 - Sistem Pembayaran Overloading (Oleh: Calvin Juniando) ===\n");
        SistemPembayaran kasir = new SistemPembayaran();

        // Memanggil method berdasarkan argumen yang dimasukkan:

        // 1. Bayar Tunai
        kasir.prosesBayar(50000);

        // 2. Bayar pakai Kartu
        kasir.prosesBayar(150000, "4532-XXXX-XXXX-8899");

        // 3. Bayar pakai E-Wallet dengan diskon
        kasir.prosesBayar(100000, "GoPay", 15000);
    }
}
