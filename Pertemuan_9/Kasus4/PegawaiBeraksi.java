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
public class PegawaiBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Kasus 4 - Inheritance Pegawai PT X (Oleh: Calvin Juniando) ===");
        System.out.println();

        Dosen d1 = new Dosen("DSN01", "Calvin Juniando", 1, LocalDate.of(1995, 5, 15), "0315059501");
        Dosen d2 = new Dosen("DSN02", "Dr. Mohammad Badrul", 2, LocalDate.of(1980, 3, 20), "0320038002");

        NonDosen nd1 = new NonDosen("NDS01", "Budi Santoso", 1, LocalDate.of(1982, 1, 12));
        NonDosen nd2 = new NonDosen("NDS02", "Davina Hanifa", 2, LocalDate.of(1996, 8, 10));

        System.out.println("-------- Data Tenaga Pendidik (Dosen 1) --------");
        d1.printPegawai();
        System.out.println();

        System.out.println("-------- Data Tenaga Pendidik (Dosen 2) --------");
        d2.printPegawai();
        System.out.println();

        System.out.println("----- Data Tenaga Kependidikan (NonDosen 1) ----");
        nd1.printPegawai();
        System.out.println();

        System.out.println("----- Data Tenaga Kependidikan (NonDosen 2) ----");
        nd2.printPegawai();
    }
}
