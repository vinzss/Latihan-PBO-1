/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Kasus4;

import java.time.LocalDate;

/**
 *
 * @author Calvin Juniando
 */
public class NonDosen extends Pegawai {

    public NonDosen(String idPegawai, String nama, int gol, LocalDate tglLahir) {
        super(idPegawai, nama, gol, tglLahir);
    }

    public long hitungTunjPegawai() {
        return 1000000;
    }

    public long hitungTotalGaji() {
        return this.hitungGapok() + this.hitungTunjPegawai();
    }

    @Override
    public void printPegawai() {
        System.out.println("ID Pegawai         : " + this.idPegawai);
        System.out.println("Nama Pegawai       : " + this.nama);
        System.out.println("Golongan           : " + this.gol);
        System.out.println("Tgl Lahir          : " + this.tglLahir);
        System.out.println("Usia               : " + this.hitungUsia() + " tahun");
        System.out.println("Gaji Pokok         : Rp " + this.hitungGapok());
        System.out.println("Tunjangan Pegawai  : Rp " + this.hitungTunjPegawai());
        System.out.println("Total Gaji         : Rp " + this.hitungTotalGaji());
    }
}
