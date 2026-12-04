/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class Segitiga extends BangunDatar {
    public float alas;
    public float tinggi;

    public Segitiga() {
    }

    public Segitiga(float alas, float tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public float luas() {
        float luas = 0.5f * alas * tinggi;
        System.out.println("Luas Segitiga          : " + luas);
        return luas;
    }

    @Override
    public float keliling() {
        float sisiMiring = (float) Math.sqrt((alas * alas) + (tinggi * tinggi));
        float keliling = alas + tinggi + sisiMiring;
        System.out.println("Keliling Segitiga      : " + keliling);
        return keliling;
    }
}
