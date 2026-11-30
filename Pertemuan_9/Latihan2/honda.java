/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
public class honda extends mobil {

    // create method tampilkan
    public void tampilkan() {
        double besarSilinder = 5.5;
        String bahanBakar = "Pertamax";
        String kategori = "Sport";

        // set value untuk method inputData
        inputanData("CRV", "Hitam", "Mewah", 4);
        // panggil method tampilkanData
        tampilkanData();
        System.out.println("Jumlah Silinder   = " + besarSilinder);
        System.out.println("Jenis Bahan Bakar = " + bahanBakar);
        System.out.println("Jenis Kategori    = " + kategori);
    }
}
