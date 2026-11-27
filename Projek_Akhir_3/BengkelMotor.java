package Projek_Akhir_3;

import java.util.Scanner;

public class BengkelMotor {

    // FUNCTION / METHOD
    static void menu() {
        System.out.println("\n=== BENGKEL MOTOR ===");
        System.out.println("1. Servis Motor");
        System.out.println("2. Keluar");
        System.out.print("Pilih: ");
    }

    // FUNCTION DENGAN PARAMETER
    static void tampilkanData(
            String plat,
            String keluhan,
            String service) {

        System.out.println("\n=== DATA SERVIS ===");
        System.out.println("Plat    : " + plat);
        System.out.println("Keluhan : " + keluhan);
        System.out.println("Service : " + service);
    }

    // FUNCTION DENGAN PARAMETER + RETURN
    static double hitungTotal(
            double jasa,
            double sparepart) {

        return jasa + sparepart;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pilihan;

        // P3: DO-WHILE
        do {

            // P4: MEMANGGIL FUNCTION
            menu();

            pilihan = input.nextInt();
            input.nextLine();

            // P3: SWITCH-CASE
            switch (pilihan) {

                case 1:

                    System.out.print("Plat Nomor : ");
                    String plat = input.nextLine();

                    System.out.print("Keluhan : ");
                    String keluhan = input.nextLine();

                    System.out.print("Jenis Service : ");
                    String service = input.nextLine();

                    System.out.print("Biaya Jasa : ");
                    double jasa = input.nextDouble();

                    System.out.print("Biaya Sparepart : ");
                    double sparepart = input.nextDouble();

                    // P4: FUNCTION DENGAN PARAMETER
                    tampilkanData(
                            plat,
                            keluhan,
                            service
                    );

                    // P4: FUNCTION + PARAMETER + RETURN
                    double total = hitungTotal(
                            jasa,
                            sparepart
                    );

                    System.out.println("Total Biaya : Rp" + total);

                    break;

                case 2:

                    System.out.println("Program selesai.");

                    break;

                default:

                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 2);

        input.close();
    }
}