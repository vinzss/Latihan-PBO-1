package Pertemuan_9.Latihan1;

/**
 *
 * @author Calvin Juniando
 */
public class sepedaGunungBeraksi {
    public static void main(String[] args) {
        System.out.println("=== Latihan 1 - Inheritance Sepeda (Oleh: Calvin Juniando) ===");
        // create object dan instansiasi ke class sepedaGunung
        sepedaGunung sg = new sepedaGunung();

        // set value method setGir dari class induk/sepeda
        sg.setGir(3);
        System.out.println("Nilai Gir   = " + sg.getGir());

        // set Value method setSadel dari class anak/sepedaGunung
        sg.setSadel(1);
        System.out.println("Nilai Sadel = " + sg.getSadel());
    }
}
