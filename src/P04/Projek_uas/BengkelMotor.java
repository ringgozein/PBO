package P04.Projek_uas;

import java.util.Scanner;

public class BengkelMotor {

    // P4: Function
    static void menu() {
        System.out.println("\n=== BENGKEL MOTOR ===");
        System.out.println("1. Servis Motor");
        System.out.println("2. Keluar");
    }

    // P4: Function + Parameter
    static void tampilkanData(String plat, String keluhan, String service) {
        System.out.println("\n=== DATA SERVIS ===");
        System.out.println("Plat    : " + plat);
        System.out.println("Keluhan : " + keluhan);
        System.out.println("Service : " + service);
    }

    // P4: Function + Parameter + Return
    static double hitungTotal(double jasa, double sparepart) {
        return jasa + sparepart;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilihan;

        // P3: Perulangan
        do {

            menu();

            pilihan = input.nextInt();
            input.nextLine();

            // P3: Percabangan
            switch (pilihan) {

                case 1:

                    // P2: Variabel + Tipe Data
                    System.out.print("Plat Nomor: ");
                    String plat = input.nextLine();

                    System.out.print("Keluhan: ");
                    String keluhan = input.nextLine();

                    System.out.print("Service: ");
                    String service = input.nextLine();

                    System.out.print("Biaya Jasa: ");
                    double jasa = input.nextDouble();

                    System.out.print("Biaya Sparepart: ");
                    double sparepart = input.nextDouble();

                    // P4
                    tampilkanData(plat, keluhan, service);

                    double total = hitungTotal(jasa, sparepart);

                    System.out.println("Total Biaya: Rp" + total);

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