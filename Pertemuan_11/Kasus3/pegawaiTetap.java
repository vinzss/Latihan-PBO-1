/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus3;

/**
 *
 * @author Calvin Juniando
 */
public class pegawaiTetap extends pegawai {
    private double gapok;
    private double tunjangan;

    public pegawaiTetap(String nip, String nama, double gapok, double tunjangan) {
        super(nip, nama);
        this.gapok = gapok;
        this.tunjangan = tunjangan;
    }

    @Override
    public double hitungGaji() {
        return gapok + tunjangan;
    }
}
