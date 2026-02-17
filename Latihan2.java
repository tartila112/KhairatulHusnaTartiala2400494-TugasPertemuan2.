// Nama : Khairatul Husna Tartila
// NIM : 2400494            
// Tugas latihan 1

import java.util.Scanner;
public class Latihan2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Peringkat berapakah kamu di kelas?: ");
        int peringkat = input.nextInt();
        input.nextLine(); // Consume the newline character

        System.out.print("Apakah kamu naik kelas? naik kelas(ya/tidak): ");
        String naikKelas = input.nextLine();

        var Hadiahkelas = peringkat == 1;
        var HadiahNaikKelas = naikKelas.equals("ya");

        var hadiah = Hadiahkelas && HadiahNaikKelas;
        System.out.println("Apakah kamu akan mendapatkan hadiah " + hadiah);

    }
}