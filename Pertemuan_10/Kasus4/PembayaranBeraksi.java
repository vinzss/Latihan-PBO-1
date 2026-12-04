/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus4;

/**
 *
 * @author Calvin Juniando
 */
public class PembayaranBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 4 - Sistem Pembayaran Overriding (Oleh: Calvin Juniando) ===\n");

        Pembayaran p1 = new PembayaranTunai(50000);
        Pembayaran p2 = new PembayaranKartu(150000, "4532-XXXX-XXXX-8899");
        Pembayaran p3 = new PembayaranEwallet(100000, "GoPay");

        p1.prosesBayar();
        p2.prosesBayar();
        p3.prosesBayar();
    }
}
