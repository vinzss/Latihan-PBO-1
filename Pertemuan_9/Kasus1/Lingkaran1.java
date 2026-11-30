/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Kasus1;

/**
 *
 * @author Calvin
 */
public class Lingkaran1 {
     protected double jariJari;
     protected double phi = 3.14;
     protected double luas;
     protected double keliling;
     
     public void setJariJari(double jariJari){
         this.jariJari = jariJari;
     }

    public double getJariJari() {
        return jariJari;
    }


    public void setKeliling(double keliling) {
        this.keliling = keliling;
    }

    public double getPhi() {
        return phi;
    }
    public double hitungLuas(){
        luas = phi*jariJari*jariJari;
        return luas;
    }
    public double hitungKeliling(){
        keliling = 2 * phi * jariJari;
        return keliling;
    }
    public void input(double r){
        setJariJari(r);
        System.out.println("jari Jari Lingkaran = " + getJariJari());
        System.out.println("Nilai Phi           = " + getPhi());
    }
    public void lingkaran(){
        System.out.println("Luas lingkaran      = " + hitungLuas());
        System.out.println("Keliling lingkaran  = " + hitungKeliling());
    }
}
