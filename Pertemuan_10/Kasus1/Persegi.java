/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class Persegi extends BangunDatar {
    public float sisi;

    public Persegi() {
    }

    public Persegi(float sisi) {
        this.sisi = sisi;
    }

    @Override
    public float luas() {
        float luas = sisi * sisi;
        System.out.println("Luas Persegi           : " + luas);
        return luas;
    }

    @Override
    public float keliling() {
        float keliling = 4 * sisi;
        System.out.println("Keliling Persegi       : " + keliling);
        return keliling;
    }
}
