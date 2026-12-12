/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public abstract class Manusia {
    public double TinggiBadan;

    public Manusia(double TB) {
        this.TinggiBadan = TB;
    }

    public double getTB() {
        return TinggiBadan;
    }

    public abstract double HtgBBI();
}
