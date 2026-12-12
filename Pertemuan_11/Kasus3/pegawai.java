/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus3;

import java.util.Locale;

/**
 *
 * @author Calvin Juniando
 */
public abstract class pegawai {
    protected String nama;
    protected String nip;

    public pegawai(String nip, String nama) {
        this.nip = nip;
        this.nama = nama;
    }

    public abstract double hitungGaji();

    public void tampilkanInfo() {
        System.out.println("NIP  : " + nip);
        System.out.println("Nama : " + nama);
        System.out.println("Gaji : Rp " + String.format(Locale.US, "%,.2f", hitungGaji()));
        System.out.println("-----------------------------------");
    }
}
