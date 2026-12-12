/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan2;

/**
 *
 * @author Calvin Juniando
 */
//abstract/super class
abstract class makhlukHidup {
    //Create abstract method
    abstract void berdiri();

    //Create method Non Abstract
    void oksigen() {
        System.out.println("- Butuh Makanan");
        System.out.println("- Butuh Minuman");
        System.out.println("- Butuh Air");
    }
}
