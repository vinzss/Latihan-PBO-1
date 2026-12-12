/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
//subclass dari Super/Abstract ClassmakhlukHidup
public class hewan extends makhlukHidup {
    //create attribut
    String kakiEmpat, kakiDua;

    //create method Konstruktor
    public hewan(String kakiEmpat, String kakiDua) {
        this.kakiEmpat = kakiEmpat;
        this.kakiDua = kakiDua;
    }

    //Create method detail dari abstract Method
    @Override
    void berdiri() {
        System.out.println("Kambing Berdiri Menggunakan = " + kakiEmpat);
        System.out.println("Ayam Berdiri Mengunakan     = " + kakiDua);
    }
}
