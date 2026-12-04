/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus4;

/**
 *
 * @author Calvin Juniando
 */
public class Pembayaran {
    protected double jumlahTagihan;

    public Pembayaran(double jumlahTagihan) {
        this.jumlahTagihan = jumlahTagihan;
    }

    public void prosesBayar() {
        System.out.println("Memproses pembayaran sebesar Rp " + jumlahTagihan);
    }
}
