/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus3;

/**
 *
 * @author Calvin Juniando
 */
public class pegawaiKontrak extends pegawai {
    private double upahperjam;
    private int jamlebur;

    public pegawaiKontrak(String nip, String nama, double upahperjam, int jamlebur) {
        super(nip, nama);
        this.upahperjam = upahperjam;
        this.jamlebur = jamlebur;
    }

    @Override
    public double hitungGaji() {
        return upahperjam * jamlebur;
    }
}
