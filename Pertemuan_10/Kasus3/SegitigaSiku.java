/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus3;

/**
 *
 * @author Calvin Juniando
 */
public class SegitigaSiku extends SegiTiga {
    private double sisiMiring;

    public SegitigaSiku(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisiMiring = Math.sqrt((alas * alas) + (tinggi * tinggi));
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public double keliling() {
        return alas + tinggi + sisiMiring;
    }
}
