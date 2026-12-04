/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class PersegiPanjang extends BangunDatar {
    public float panjang;
    public float lebar;

    public PersegiPanjang() {
    }

    public PersegiPanjang(float panjang, float lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public float luas() {
        float luas = panjang * lebar;
        System.out.println("Luas Persegi Panjang     : " + luas);
        return luas;
    }

    @Override
    public float keliling() {
        float keliling = 2 * (panjang + lebar);
        System.out.println("Keliling Persegi Panjang : " + keliling);
        return keliling;
    }
}
