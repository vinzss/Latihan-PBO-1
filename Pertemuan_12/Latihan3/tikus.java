/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
class tikus implements hewan {
    // Untuk mengakses method interface, interface harus diimplementasikan
    // (seperti diwariskan atau diturunkan) dengan class lain dengan keyword
    // implements (sebagai ganti extends). Bentuk atau isi dari method interface
    // tersedia oleh class yang mengimplementasikannya.
    @Override
    public void suaraHewan() {
        // Bentuk dari method suaraHewan() tersedia disini
        System.out.println("Tikus bersuara  : Ciit ciit");
    }

    @Override
    public void tidur() {
        // Bentuk dari method tidur() tersedia disini
        System.out.println("Tikus tidur     : Zzz");
    }
}
