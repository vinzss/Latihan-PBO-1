/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Latihan5;

/**
 *
 * @author Calvin Juniando
 */
//class implement dari interface bangunDatar
public class segiTiga implements bangunDatar {
    //create attribut
    int alas, tinggi;

    //create method Konstruktor
    public segiTiga(int alas, int tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    //create method Override
    @Override
    public double hitungLuas() {
        double luas = (alas * tinggi) / 2;
        return luas;
    }

    //Create method Override
    @Override
    public double hitungKeliling() {
        double keliling = alas + tinggi + tinggi;
        return keliling;
    }
}
