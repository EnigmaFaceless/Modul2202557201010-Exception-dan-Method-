/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package method2;
import java.util.Scanner;
/**
 *
 * @author lenovo
 * 8
 * 
 */
public class Percobaan2 {
    public double luas_lingkaran(int diameter) {
        int jari2 = diameter/2;
        double luas = Math.PI*Math.pow(jari2, 2);
        return luas;
    }
    public double volume_tabung(int diameter, int tinggi){
     int jari2 = diameter/2;
     return Math.PI*jari2*jari2*tinggi;
    }
    public double volume_kerucut(int diameter,int tinggi){
        int jari2=diameter/2;
        return (1.0/3.0)*Math.PI*jari2*jari2*tinggi;
    }
    public double volume_bola(int diameter){
        int jari2=diameter/2;
        return (4.0/3.0)*Math.PI*Math.pow(jari2, 3);
    }
    public static void main(String[] args) {
        // Input
        Scanner input = new Scanner(System.in);
            Percobaan2 p2 = new Percobaan2 ();
        System.out.print("Masukkan diameter : ");
        int diameter = input.nextInt();
        
        System.out.print("Masukkan tinggi : ");
                
        int tinggi = input.nextInt();
        
        System.out.println("Luas Lingkaran = " + p2.luas_lingkaran(diameter));
        System.out.println("Volume Tabung = " + p2.volume_tabung(diameter, tinggi));
        System.out.println("Volume Kerucut = " + p2.volume_kerucut(diameter, tinggi));
        System.out.println("Volume Bola = " + p2.volume_bola(diameter));
    }
    
}
