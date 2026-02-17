// Nama : Khairatul Husna Tartila
// NIM : 2400494
// Tugas latihan 1

import java.util.Scanner;
public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        System.out.println("=== Operasi Matematika (+-*/) 3 buah bilangan ===");
        
        System.out.print("\nMasukkan angka pertama: ");
        Double angka1 = input.nextDouble();
        
        System.out.print("Masukkan angka kedua: ");
        Double angka2 = input.nextDouble();
        
        System.out.print("Masukkan angka ketiga: ");
        Double angka3 = input.nextDouble();
         
        System.out.println("\nHasil operasi matematika (+-*/) dari: " + angka1 + ", " + angka2 +", " + angka3);
        
        Double penjumlahan = angka1 + angka2 + angka3;
        Double pengurangan = angka1 - angka2 - angka3;
        Double perkalian = angka1 * angka2 * angka3;
        Double pembagian=angka1 / angka2 / angka3;
        
        System.out.println("\nHasil penjumlahannya adalah\t: " + penjumlahan);
        System.out.println("Hasil pengurangannnya adalah\t: " + pengurangan);
        System.out.println("Hasil perkaliannya adalah\t: " + perkalian);
        System.out.println("Hasil pembagiannya adalah\t: " + pembagian);
        
        input.close();
    }
}
