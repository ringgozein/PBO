package P09.Projek_uas;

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
        System.out.println("=== DATA BUKU ===");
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

        Buku buku1 = new Buku(judul, namaPenulis, tahunTerbit);

        buku1.tampilkanInfo();

        input.close();
    }
}