/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class Ayam extends Unggas {
    private String jenis;
    private String ciri;

    public Ayam() {
        suara = "Petok-Petok....";
        berkembangBiak = "Bertelur";
        this.jenis = "Ayam Kampung";
        this.ciri = "Bulu Bercorak Putih Hitam";
    }

    @Override
    public void cetak() {
        System.out.println("========= Data Hewan Unggas Ayam ============");
        System.out.println("Suara          :" + suara);
        System.out.println("Berkembangbiak :" + berkembangBiak);
        System.out.println("Jenis          :" + jenis);
        System.out.println("Ciri           :" + ciri);
    }
}
