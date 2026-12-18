/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class Lingkaran extends BangunDatar implements Keliling, Simetri {
    public int jejari;

    @Override
    public double hitungLuas() {
        return Math.PI * this.jejari * this.jejari;
    }

    @Override
    public double hitungKeliling() {
        return 2 * Math.PI * this.jejari;
    }

    @Override
    public double simPutar() {
        return Double.POSITIVE_INFINITY;
    }

    @Override
    public double simLipat() {
        return Double.POSITIVE_INFINITY;
    }

    @Override
    public void tampilHasil() {
        System.out.println("Lingkaran");
        System.out.println("---------------");
        System.out.println("Luasnya         : " + this.hitungLuas());
        System.out.println("Kelilingnya     : " + this.hitungKeliling());
        System.out.println("Sim. Lipat      : " + this.simLipat());
        System.out.println("Sim. Putar      : " + this.simPutar());
    }
}
