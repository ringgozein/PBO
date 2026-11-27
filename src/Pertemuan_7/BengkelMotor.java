package Pertemuan_7;

import java.util.Scanner;

public class BengkelMotor {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // A. Typical Calling Sequence
        menu();
    }

    // Method menu
    public static void menu() {

        System.out.println("=== BENGKEL MOTOR ===");
        System.out.println("1. Servis Motor");
        System.out.println("2. Keluar");
        System.out.print("Pilih menu: ");

        int pilihan = input.nextInt();
        input.nextLine();

        if (pilihan == 1) {
            inputDataServis();
        } else {
            System.out.println("Program selesai.");
        }
    }

    // Method untuk memasukkan data servis
    public static void inputDataServis() {

        System.out.println("\n=== INPUT DATA SERVIS ===");

        System.out.print("Plat Nomor    : ");
        String plat = input.nextLine();

        System.out.print("Keluhan       : ");
        String keluhan = input.nextLine();

        System.out.print("Jenis Service : ");
        String service = input.nextLine();

        System.out.print("Biaya Jasa    : ");
        double jasa = input.nextDouble();

        System.out.print("Biaya Sparepart : ");
        double sparepart = input.nextDouble();

        // Membuat object DataServis
        DataServis data = new DataServis(
                plat,
                keluhan,
                service,
                jasa,
                sparepart
        );

        // Memanggil method dengan reference variable
        tampilkanData(data);
    }

    // B. Call Frame - Simple Variables
    public static double hitungTotal(double jasa, double sparepart) {

        double total = jasa + sparepart;

        return total;
    }

    // C. Call Frame - Reference Variables
    public static void tampilkanData(DataServis data) {

        System.out.println("\n=== DATA SERVIS ===");

        System.out.println("Plat Nomor      : " + data.getPlat());
        System.out.println("Keluhan         : " + data.getKeluhan());
        System.out.println("Jenis Service   : " + data.getService());
        System.out.println("Biaya Jasa      : Rp" + data.getJasa());
        System.out.println("Biaya Sparepart : Rp" + data.getSparepart());

        // Memanggil method hitungTotal
        double total = hitungTotal(
                data.getJasa(),
                data.getSparepart()
        );

        System.out.println("Total Biaya     : Rp" + total);
    }
}