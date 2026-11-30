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
public class Dosen extends Pegawai {
    private String nidn;

    public Dosen(String idPegawai, String nama, int gol, LocalDate tglLahir, String nidn) {
        super(idPegawai, nama, gol, tglLahir);
        this.nidn = nidn;
    }

    public long hitungTunjPegawai() {
        return 1500000;
    }

    public long hitungTunjFungsional() {
        if (this.hitungUsia() < 40) {
            return 1700000;
        } else {
            return 2000000;
        }
    }

    public long hitungTotalGaji() {
        return this.hitungGapok() + this.hitungTunjPegawai() + this.hitungTunjFungsional();
    }

    @Override
    public void printPegawai() {
        System.out.println("ID Pegawai         : " + this.idPegawai);
        System.out.println("Nama Pegawai       : " + this.nama);
        System.out.println("Golongan           : " + this.gol);
        System.out.println("Tgl Lahir          : " + this.tglLahir);
        System.out.println("NIDN               : " + this.nidn);
        System.out.println("Usia               : " + this.hitungUsia() + " tahun");
        System.out.println("Gaji Pokok         : Rp " + this.hitungGapok());
        System.out.println("Tunjangan Pegawai  : Rp " + this.hitungTunjPegawai());
        System.out.println("Tunj. Fungsional   : Rp " + this.hitungTunjFungsional());
        System.out.println("Total Gaji         : Rp " + this.hitungTotalGaji());
    }
}
