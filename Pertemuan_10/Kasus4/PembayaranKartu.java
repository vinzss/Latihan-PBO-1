/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus4;

/**
 *
 * @author Calvin Juniando
 */
public class PembayaranKartu extends Pembayaran {
    private String nomorKartu;
    private double biayaAdmin = 2500;

    public PembayaranKartu(double jumlahTagihan, String nomorKartu) {
        super(jumlahTagihan);
        this.nomorKartu = nomorKartu;
    }

    @Override
    public void prosesBayar() {
        double totalBayar = jumlahTagihan + biayaAdmin;
        System.out.println("=== PEMBAYARAN KARTU ===");
        System.out.println("Nomor Kartu   : " + nomorKartu);
        System.out.println("Tagihan Awal  : Rp " + jumlahTagihan);
        System.out.println("Biaya Admin   : Rp " + biayaAdmin);
        System.out.println("Total Bayar   : Rp " + totalBayar);
        System.out.println("Status        : Lunas via mesin EDC.\n");
    }
}
