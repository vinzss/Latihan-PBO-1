/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Latihan5;

/**
 *
 * @author Calvin Juniando
 */
public class bangunDatarBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 5 - Interface Bangun Datar (Oleh: Calvin Juniando) ===");
        System.out.println();

        System.out.println("Segi Tiga");
        //create object dan instansiasi ke class SegiTiga
        segiTiga st = new segiTiga(8, 12);
        System.out.println("Luas Segi Tiga          = " + st.hitungLuas());
        System.out.println("Keliling Segi Tiga      = " + st.hitungKeliling());
        System.out.println("");

        System.out.println("Persegi Panjang");
        //Create Object dan Instansiasi ke clas PersegiPanjang
        persegiPanjang pp = new persegiPanjang(15, 10);
        System.out.println("Luas Persegi Panjang    = " + pp.hitungLuas());
        System.out.println("Keliling Persegi Panjang= " + pp.hitungKeliling());
    }
}
