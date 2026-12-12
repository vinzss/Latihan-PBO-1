/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class TransferBank extends Pembayaran {
    private String namaBank;

    public TransferBank(String namaPelanggan, double jumlah, String namaBank) {
        super(namaPelanggan, jumlah);
        this.namaBank = namaBank;
    }

    @Override
    public void prosesBayar() {
        System.out.println("Memproses transfer via bank " + namaBank + "...");
        cetakStruk();
    }
}
