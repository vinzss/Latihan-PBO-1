/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_10.Latihan4;

/**
 *
 * @author Calvin Juniando
 */
public class SepedaGunung extends Sepeda {
    @Override
    public void setGir(int pertambahanGir) {
        super.setGir(pertambahanGir);
        gir = 2 * getGir();
    }
}
