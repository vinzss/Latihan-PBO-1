/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
//subclass dari abstract ClassBangunDatar
public class lingkaran extends bangunDatar {
    //create attribut
    int jejari;

    //create method Override
    @Override
    double hitungLuas() {
        return Math.PI * this.jejari * this.jejari;
    }

    //create method Override
    @Override
    double hitungKeliling() {
        return 2 * Math.PI * this.jejari;
    }
}
