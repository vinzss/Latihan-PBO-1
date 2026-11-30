/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class Sapi extends Mamalia {
    private String nama;
    private String umur;

    public Sapi() {
        suara = "Hemoh..";
        berkembangbiak = "Beranak";
        this.nama = "Sapi";
        this.umur = "1";
    }

    @Override
    public void cetak() {
        System.out.println("========= Data Hewan Mamalia Sapi ===========");
        System.out.println("Suara           :" + suara);
        System.out.println("Berkembang Biak :" + berkembangbiak);
        System.out.println("Nama            :" + nama);
        System.out.println("Umur            :" + umur + " tahun");
    }
}
