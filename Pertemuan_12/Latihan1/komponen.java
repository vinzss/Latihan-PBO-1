/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
abstract class komponen {
    //create method non abstract
    void tampilkan() {
        System.out.println("   Aplikasi Abtract Class   ");
        System.out.println("----------------------------");
        System.out.println("");
    }

    //create Abstract method
    abstract void bahan_bahan();
    abstract void peralatan();
    abstract void proses_Pembuatan();
}
