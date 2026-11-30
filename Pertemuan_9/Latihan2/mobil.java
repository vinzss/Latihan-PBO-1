/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
public class mobil {
    // Deklarasi attribut/property
    private String merk, warna, jenis;
    private int jumlahPintu;

    // create method set
    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public void setJumlahPintu(int jumlahPintu) {
        this.jumlahPintu = jumlahPintu;
    }

    // create method get
    public String getMerk() {
        return merk;
    }

    public String getWarna() {
        return warna;
    }

    public String getJenis() {
        return jenis;
    }

    public int getJumlahPintu() {
        return jumlahPintu;
    }

    // create method tampilkan data
    public void tampilkanData() {
        System.out.println("Merk Mobil        = " + getMerk());
        System.out.println("Warna Mobil       = " + getWarna());
        System.out.println("Jumlah Pintu      = " + getJumlahPintu());
        System.out.println("Jenis Mobil       = " + getJenis());
    }

    // create method inputData
    public void inputanData(String m, String w, String j, int jp) {
        setMerk(m);
        setWarna(w);
        setJenis(j);
        setJumlahPintu(jp);
    }
}
