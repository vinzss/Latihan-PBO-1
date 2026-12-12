/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
//abstract/super class
public abstract class bangunDatar {
    //Create abstract method
    abstract double hitungLuas();
    abstract double hitungKeliling();

    //Create method Non Abstract
    void tampilHasil() {
        System.out.println("Luasnya         = " + this.hitungLuas());
        System.out.println("Kelilingnya     = " + this.hitungKeliling());
        System.out.println("");
    }
}
