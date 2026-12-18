/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan_12.Kasus2;

import java.util.Scanner;

/**
 *
 * @author Calvin Juniando
 */
public class barang extends gudang {
    public static Scanner input = new Scanner(System.in);

    private String nama;
    private int idBarang;
    private int harga;
    private int jumlah;
    private int total;

    @Override
    public void setData() {
        System.out.print("Masukkan Nama Barang   : ");
        this.nama = input.nextLine();
        System.out.print("Masukkan Harga Barang  : ");
        this.harga = Integer.parseInt(input.nextLine().trim());
        System.out.print("Masukkan Jumlah Barang : ");
        this.jumlah = Integer.parseInt(input.nextLine().trim());
        this.total = this.harga * this.jumlah;
    }

    @Override
    public void tampil() {
        System.out.println("ID Barang : " + this.idBarang);
        System.out.println("Nama      : " + this.nama);
        System.out.println("Harga     : Rp " + this.harga);
        System.out.println("Jumlah    : " + this.jumlah);
        System.out.println("Total     : Rp " + this.total);
        System.out.println("-----------------------------------");
    }

    @Override
    public int getId() {
        return this.idBarang;
    }

    @Override
    public void setId() {
        this.idBarang = 1;
    }

    @Override
    public void setId(int id) {
        this.idBarang = id + 1;
    }
}
