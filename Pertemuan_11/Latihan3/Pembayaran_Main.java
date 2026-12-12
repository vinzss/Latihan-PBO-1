/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class Pembayaran_Main {
    public static void main(String[] args) {
        System.out.println("=== Latihan 3 - Abstract Class Pembayaran (Oleh: Calvin Juniando) ===");
        System.out.println();

        Pembayaran p1 = new TransferBank("Budi", 150000, "BCA");
        Pembayaran p2 = new EWallet("Sari", 75000, "GoPay");

        p1.prosesBayar();
        p2.prosesBayar();
    }
}
