package per7tujuh;

import java.util.Scanner;

public class utama {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM   : ");
        String npm = input.nextLine();

        System.out.print("Masukkan Kelas : ");
        String kelas = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nama, npm, kelas);

        System.out.println("\n--- DATA MAHASISWA ---");
        mhs.tampilkanData();
    }
}
