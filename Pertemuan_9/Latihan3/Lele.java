/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class Lele extends Ikan {
    private String Ciri;
    private String Berat;

    public Lele() {
        suara = "------";
        napas = "Insang";
        this.Ciri = "Berwarna Hitam Keputihan";
        this.Berat = "3";
    }

    @Override
    public void cetak() {
        System.out.println("========= Data Hewan Ikan Lele ==============");
        System.out.println("Suara          :" + suara);
        System.out.println("Bernapas       :" + napas);
        System.out.println("Ciri           :" + Ciri);
        System.out.println("Berat          :" + Berat + " Kg");
    }
}
