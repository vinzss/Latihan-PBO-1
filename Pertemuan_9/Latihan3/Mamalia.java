/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Latihan3;

/**
 *
 * @author Calvin Juniando
 */
public class Mamalia extends Hewan {
    protected String berkembangbiak;

    public Mamalia() {
        this.berkembangbiak = "beranak";
    }

    @Override
    public void cetak() {
        System.out.println("Mamalia Berkembang Biak " + berkembangbiak);
    }
}
