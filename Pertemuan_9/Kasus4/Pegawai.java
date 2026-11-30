/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Kasus4;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author Calvin Juniando
 */
public class Pegawai {
    protected String idPegawai;
    protected String nama;
    protected int gol;
    protected LocalDate tglLahir;

    public Pegawai(String idPegawai, String nama, int gol, LocalDate tglLahir) {
        this.idPegawai = idPegawai;
        this.nama = nama;
        this.gol = gol;
        this.tglLahir = tglLahir;
    }

    public int hitungUsia() {
        LocalDate hariIni = LocalDate.now();
        return Period.between(this.tglLahir, hariIni).getYears();
    }

    public long hitungGapok() {
        long gapok = 0;
        if (this.gol == 1) {
            if (this.hitungUsia() < 40) {
                gapok = 3500000;
            } else {
                gapok = 4500000;
            }
        } else if (this.gol == 2) {
            if (this.hitungUsia() < 40) {
                gapok = 5000000;
            } else {
                gapok = 6000000;
            }
        }
        return gapok;
    }

    public void printPegawai() {
        System.out.println("ID Pegawai         : " + this.idPegawai);
        System.out.println("Nama Pegawai       : " + this.nama);
        System.out.println("Golongan           : " + this.gol);
        System.out.println("Tgl Lahir          : " + this.tglLahir);
        System.out.println("Usia               : " + this.hitungUsia() + " tahun");
        System.out.println("Gaji Pokok         : Rp " + this.hitungGapok());
    }
}
