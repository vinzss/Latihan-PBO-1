/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
abstract class Pembayaran {
    protected String namaPelanggan;
    protected double jumlah;

    public Pembayaran(String namaPelanggan, double jumlah) {
        this.namaPelanggan = namaPelanggan;
        this.jumlah = jumlah;
    }

    // Method abstrak: wajib diimplementasikan oleh subclass
    public abstract void prosesBayar();

    // Method konkret: dipakai bersama oleh semua subclass
    public void cetakStruk() {
        System.out.println("Pelanggan : " + namaPelanggan);
        System.out.println("Nominal   : Rp" + jumlah);
        System.out.println("Status    : Berhasil\n");
    }
}
