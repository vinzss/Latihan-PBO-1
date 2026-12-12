/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class EWallet extends Pembayaran {
    private String provider;

    public EWallet(String namaPelanggan, double jumlah, String provider) {
        super(namaPelanggan, jumlah);
        this.provider = provider;
    }

    @Override
    public void prosesBayar() {
        System.out.println("Memproses pembayaran QR/saldo " + provider + "...");
        cetakStruk();
    }
}
