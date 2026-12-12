/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_11.Kasus1;

/**
 *
 * @author Calvin Juniando
 */
public class Laki_laki extends Manusia {
    public Laki_laki(double TB) {
        super(TB);
    }

    @Override
    public double HtgBBI() {
        return (super.getTB() - 100) * 0.9;
    }
}
