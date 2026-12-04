/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus3;

/**
 *
 * @author Calvin Juniando
 */
public class SegitigaSamaSisi extends SegiTiga {
    private double sisi;

    public SegitigaSamaSisi(double sisi) {
        this.sisi = sisi;
        this.alas = sisi;
        this.tinggi = (Math.sqrt(3) / 2) * sisi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public double keliling() {
        return 3 * sisi;
    }
}
