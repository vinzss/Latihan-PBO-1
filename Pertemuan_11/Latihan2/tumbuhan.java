/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
//subclass dari super/Abstract classMakhlukHidup
public class tumbuhan extends makhlukHidup {
    //create attribut
    String akar;

    //create method Konstruktor
    public tumbuhan(String akar) {
        this.akar = akar;
    }

    //Create method detail dari abstract Method
    @Override
    void berdiri() {
        System.out.println("Tumbuhan Berdiri dengan = " + akar);
    }
}
