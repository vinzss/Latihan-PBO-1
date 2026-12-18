/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
//class Implement dari interface komponenMobil
public class komponenMobilBeraksi implements komponenMobil {
    //main class
    public static void main(String[] args) {
        System.out.println("=== Latihan 2 - Interface Komponen Mobil (Oleh: Calvin Juniando) ===");
        System.out.println();

        //create object dan instansiasi ke mainclass
        komponenMobilBeraksi data = new komponenMobilBeraksi();
        data.mesin();
        data.design();
    }

    @Override
    public void mesin() {
        System.out.println("Kecepatan Mobil      = " + kecepatan);
    }

    @Override
    public void design() {
        System.out.println("Mempunyai Model      = " + model);
    }
}
