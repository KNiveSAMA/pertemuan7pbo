package per7tiga;

import java.util.Scanner;

public class utama {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tanggal = input.nextInt();

        TebakLahir tl = new TebakLahir();

        int hasil = tl.hitungDigit(bulan, tanggal);

        System.out.println("Hasil akhir (kode lahir) = " + hasil);
    }
}

