/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Latihan5;

/**
 *
 * @author Calvin Juniando
 */
//implementasi dari interface bangunDatar
public class persegiPanjang implements bangunDatar {
    //create attribut
    int panjang, lebar;

    //create method Konstruktor
    public persegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    //create method Override
    @Override
    public double hitungLuas() {
        double luas = panjang * lebar;
        return luas;
    }

    @Override
    public double hitungKeliling() {
        double keliling = 2 * (panjang + lebar);
        return keliling;
    }
}
