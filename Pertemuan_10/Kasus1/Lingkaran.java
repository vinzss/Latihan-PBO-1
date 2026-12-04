/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class Lingkaran extends BangunDatar {
    public float r;

    public Lingkaran() {
    }

    public Lingkaran(float r) {
        this.r = r;
    }

    @Override
    public float luas() {
        float luas = 3.14f * r * r;
        System.out.println("Luas Lingkaran         : " + luas);
        return luas;
    }

    @Override
    public float keliling() {
        float keliling = 2 * 3.14f * r;
        System.out.println("Keliling Lingkaran     : " + keliling);
        return keliling;
    }
}
