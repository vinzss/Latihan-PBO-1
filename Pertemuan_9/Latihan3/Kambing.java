/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class Kambing extends Mamalia {
    private String nama;
    private String umur;

    public Kambing() {
        suara = "Embek....";
        berkembangbiak = "Beranak";
        this.nama = "Si Ling";
        this.umur = "2";
    }

    @Override
    public void cetak() {
        System.out.println("========= Data Hewan Mamalia Kambing ========");
        System.out.println("Suara          :" + suara);
        System.out.println("Berkembangbiak :" + berkembangbiak);
        System.out.println("Nama           :" + nama);
        System.out.println("umur           :" + umur + " tahun");
    }
}
