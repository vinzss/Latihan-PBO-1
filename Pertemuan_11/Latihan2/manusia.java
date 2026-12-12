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
public class manusia extends makhlukHidup {
    //create attribut
    String duaKaki;

    //create Method Konstruktor
    public manusia(String duaKaki) {
        this.duaKaki = duaKaki;
    }

    //Create method detail dari abstract Method
    @Override
    void berdiri() {
        System.out.println("Manusia Berdiri Menggunakan = " + duaKaki);
    }
}
