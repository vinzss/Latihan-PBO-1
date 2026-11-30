/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_9.Kasus1;

/**
 *
 * @author Calvin
 */
public class main {
    public static void main(String[] args) {
        System.out.println("=== kasus 1 - inheritence lingkran by calvin Juniando");
        Lingkaran2 obj = new Lingkaran2();
        
        System.out.println("1. Lngkaran");
        System.out.println("------------------------");
        obj.input(7.0);
        obj.lingkaran();
        System.out.println();
        System.out.println("2. Tabung");
        System.out.println("------------------------");
        obj.volumeTabung(10.0);
        
    }
}
