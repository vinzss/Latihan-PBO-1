/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
//subclass dari super/Abstract ClassBangunDatar
public class persegiPanjang extends bangunDatar {
    //create attribut
    int panjang, lebar;

    //create method Override
    @Override
    double hitungLuas() {
        return this.panjang * this.lebar;
    }

    //create method Override
    @Override
    double hitungKeliling() {
        return 2 * (this.panjang + this.lebar);
    }
}
