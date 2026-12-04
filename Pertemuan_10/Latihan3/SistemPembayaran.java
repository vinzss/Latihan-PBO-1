/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class SistemPembayaran {
    // 1. Overloading untuk pembayaran TUNAI (1 parameter: double)
    public void prosesBayar(double jumlahTagihan) {
        System.out.println("=== PEMBAYARAN TUNAI ===");
        System.out.println("Total Tagihan : Rp " + jumlahTagihan);
        System.out.println("Status        : Lunas dengan uang tunai.\n");
    }

    // 2. Overloading untuk pembayaran KARTU (2 parameter: double, String)
    public void prosesBayar(double jumlahTagihan, String nomorKartu) {
        System.out.println("=== PEMBAYARAN KARTU ===");
        System.out.println("Total Tagihan : Rp " + jumlahTagihan);
        System.out.println("Nomor Kartu   : " + nomorKartu);
        System.out.println("Status        : Lunas via mesin EDC.\n");
    }

    // 3. Overloading untuk pembayaran E-WALLET + DISKON (3 parameter: double, String, double)
    public void prosesBayar(double jumlahTagihan, String namaEwallet, double diskon) {
        double totalAkhir = jumlahTagihan - diskon;
        System.out.println("=== PEMBAYARAN E-WALLET ===");
        System.out.println("Aplikasi      : " + namaEwallet);
        System.out.println("Tagihan Awal  : Rp " + jumlahTagihan);
        System.out.println("Diskon        : Rp " + diskon);
        System.out.println("Total Akhir   : Rp " + totalAkhir);
        System.out.println("Status        : Lunas via QRIS.\n");
    }
}
