/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;
/**
 *
 * @author lenovo
 */
public class Percobaan3 {
    public double
            luas_persegi_panjang(int panjang, int lebar){
    return panjang * lebar;
}
            public double 
                    luas_segitiga(int alas, int tinggi){
                        return 0.5*alas*tinggi;
                    }
                    public double luas_lingkaran (int jari2){
                        return Math.PI*jari2*jari2;
                    }
                    public static void main(String[] args) {
        Percobaan3 p3 = new Percobaan3();
        
        int panjang = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Panjang : "));
        int lebar = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Lebar : "));
        int alas = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Alas"));
        int tinggi = Integer.parseInt(JOptionPane.showInputDialog ("Masukkan Tinggi : "));
        int jari2 = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Jari-Jari"));
        
        double persegiPanjang = 
                p3.luas_persegi_panjang(panjang, lebar);
        double segitiga =
                p3.luas_segitiga(alas, tinggi);
        double lingkaran =
                p3.luas_lingkaran(jari2);
        JOptionPane.showMessageDialog(null, "Luas Persegi Panjang adalah : "+persegiPanjang);
        JOptionPane.showMessageDialog(null, "Luas Segitiga adalah : "+segitiga);
        JOptionPane.showMessageDialog(null, "Luas Lingkaran adalah : "+lingkaran);
                        System.out.println("Luas Persegi Panjang adalah "+persegiPanjang);
                        System.out.println("Luas Segitiga adalah "+segitiga);
                        System.out.println("Luas Lingkaran adalah "+lingkaran);    
    }
}
