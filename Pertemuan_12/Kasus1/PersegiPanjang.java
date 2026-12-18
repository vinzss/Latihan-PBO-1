/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class PersegiPanjang extends BangunDatar implements Keliling, Simetri {
    public int panjang;
    public int lebar;

    @Override
    public double hitungLuas() {
        return this.panjang * this.lebar;
    }

    @Override
    public double hitungKeliling() {
        return 2 * (this.panjang + this.lebar);
    }

    @Override
    public double simPutar() {
        return 2.0;
    }

    @Override
    public double simLipat() {
        return 2.0;
    }

    @Override
    public void tampilHasil() {
        System.out.println("Persegi Panjang");
        System.out.println("---------------");
        System.out.println("Luasnya         : " + this.hitungLuas());
        System.out.println("Kelilingnya     : " + this.hitungKeliling());
        System.out.println("Sim. Lipat      : " + this.simLipat());
        System.out.println("Sim. Putar      : " + this.simPutar());
    }
}
