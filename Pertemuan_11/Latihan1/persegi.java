/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
//subclass dari abstract/super classBangunDatar
public class persegi extends bangunDatar {
    //create attribut
    int sisi;

    //create method Override
    @Override
    double hitungLuas() {
        return this.sisi * this.sisi;
    }

    //create method Override
    @Override
    double hitungKeliling() {
        return 4 * this.sisi;
    }
}
