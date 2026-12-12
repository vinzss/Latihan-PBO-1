/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus3;

/**
 *
 * @author Calvin Juniando
 */
public class pegawain_Main {
    public static void main(String[] args) {
        System.out.println("=== Kasus 3 - Abstract Class Pegawai (Oleh: Calvin Juniando) ===");
        System.out.println("=== DATA GAJI PEGAWAI ===");

        pegawai p1 = new pegawaiTetap("PT-001", "Budi Santoso", 6000000, 2000000);
        pegawai p2 = new pegawaiKontrak("PK-002", "Siti Aminah", 50000, 160);

        p1.tampilkanInfo();
        p2.tampilkanInfo();
    }
}
