package P10.Quiz;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Input jumlah hewan
        System.out.print("Masukkan jumlah hewan: ");
        int jumlah = Integer.parseInt(input.nextLine());

        // Membuat array
        Hewan[] daftarHewan = new Hewan[jumlah];

        // Perulangan input hewan
        for (int i = 0; i < jumlah; i++) {

            System.out.println("\n===== HEWAN KE-" + (i + 1) + " =====");

            System.out.println("1. Herbivora");
            System.out.println("2. Karnivora");
            System.out.println("3. Omnivora");

            System.out.print("Pilih jenis hewan: ");
            int pilihan = Integer.parseInt(input.nextLine());

            System.out.print("Nama hewan: ");
            String nama = input.nextLine();

            System.out.print("Umur: ");
            int umur = Integer.parseInt(input.nextLine());

            System.out.print("Jenis: ");
            String jenis = input.nextLine();

            System.out.print("Habitat: ");
            String habitat = input.nextLine();

            System.out.print("Keunikan: ");
            String keunikan = input.nextLine();

            // Switch-case
            switch (pilihan) {

                case 1:
                    daftarHewan[i] = new Herbivora(
                        nama, umur, jenis, habitat, keunikan
                    );
                    break;

                case 2:
                    daftarHewan[i] = new Karnivora(
                        nama, umur, jenis, habitat, keunikan
                    );
                    break;

                case 3:
                    daftarHewan[i] = new Omnivora(
                        nama, umur, jenis, habitat, keunikan
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
                    i--;
                    continue;
            }

            System.out.println("Data berhasil disimpan!");
        }

        // Menampilkan seluruh data
        System.out.println("\n===== DATA SELURUH HEWAN =====");

        for (Hewan h : daftarHewan) {

            System.out.println("\n----------------------");

            h.info();
            h.makan();
        }

        input.close();
    }
}