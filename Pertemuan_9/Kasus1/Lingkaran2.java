/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Kasus1;

/**
 *
 * @author Calvin
 */
public class Lingkaran2 extends Lingkaran1{
    private double tinggi;
    
    public void volumeTabung (double tinggi){
        this.tinggi = tinggi;
        double volume = hitungLuas()*this.tinggi;
        System.out.println("Tinggi tabung    = "+ this.tinggi);
        System.out.println("Volume Tabung    = "+ volume);
    }
}
