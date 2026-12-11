package P07.Quiz;

import java.util.Scanner;

public class Buku {

    String judul;
    String namaPenulis;
    int tahunTerbit;

    Buku(String judul, String namaPenulis, int tahunTerbit) {
        this.judul = judul;
        this.namaPenulis = namaPenulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkanInfo() {
        System.out.println("=== DATA BUKU RINGGO ===");
        System.out.println("========================");
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + namaPenulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan judul buku: ");
        String judul = input.nextLine();

        System.out.print("Masukkan nama penulis: ");
        String namaPenulis = input.nextLine();

        System.out.print("Masukkan tahun terbit: ");
        int tahunTerbit = input.nextInt();
        input.nextLine();

        Buku buku1 = new Buku(judul, namaPenulis, tahunTerbit);

        System.out.print("Masukkan judul buku ke 2: ");
        String judul2 = input.nextLine();

        System.out.print("Masukkan nama penulis: ");
        String namaPenulis2 = input.nextLine();

        System.out.print("Masukkan tahun terbit: ");
        int tahunTerbit2 = input.nextInt();

        Buku buku2 = new Buku(judul2, namaPenulis2, tahunTerbit2);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();

        input.close();
    }
}