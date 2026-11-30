/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
public class sepedaGunung extends sepeda {
    // Deklarasi attribut/property
    private int sadel;

    // create method set
    public void setSadel(int jumlah) {
        sadel = getGir() - jumlah;
    }

    // create method get
    public int getSadel() {
        return sadel;
    }
}
