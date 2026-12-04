/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus4;

/**
 *
 * @author Calvin Juniando
 */
public class PembayaranTunai extends Pembayaran {

    public PembayaranTunai(double jumlahTagihan) {
        super(jumlahTagihan);
    }

    @Override
    public void prosesBayar() {
        System.out.println("=== PEMBAYARAN TUNAI ===");
        System.out.println("Total Tagihan : Rp " + jumlahTagihan);
        System.out.println("Status        : Lunas dengan uang tunai.\n");
    }
}
