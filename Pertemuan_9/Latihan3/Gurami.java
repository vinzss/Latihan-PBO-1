/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class Gurami extends Ikan {
    private String Ciri;
    private String Berat;

    public Gurami() {
        suara = "-----";
        napas = "Insang";
        this.Ciri = "Berwarna Hitam";
        this.Berat = "2";
    }

    @Override
    public void cetak() {
        System.out.println("========= Data Hewan Ikan Gurami ============");
        System.out.println("Suara          :" + suara);
        System.out.println("Bernapas       :" + napas);
        System.out.println("Ciri           :" + Ciri);
        System.out.println("Berat          :" + Berat + " Kg");
    }
}
