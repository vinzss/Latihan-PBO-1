/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus4;

/**
 *
 * @author Calvin Juniando
 */
public class PembayaranEwallet extends Pembayaran {
    private String namaEwallet;

    public PembayaranEwallet(double jumlahTagihan, String namaEwallet) {
        super(jumlahTagihan);
        this.namaEwallet = namaEwallet;
    }

    @Override
    public void prosesBayar() {
        double cashback = jumlahTagihan * 0.10;
        System.out.println("=== PEMBAYARAN E-WALLET ===");
        System.out.println("Aplikasi      : " + namaEwallet);
        System.out.println("Total Tagihan : Rp " + jumlahTagihan);
        System.out.println("Cashback (10%): Rp " + cashback);
        System.out.println("Status        : Lunas via QRIS.\n");
    }
}
