package P06.Projek_uas;

import java.util.Scanner;

public class BengkelMotor {

    // =====================================================
    // P4: FUNCTION
    // =====================================================
    static void menu() {
        System.out.println("\n=== BENGKEL MOTOR ===");
        System.out.println("1. Servis Motor");
        System.out.println("2. Keluar");
    }
 
    // =====================================================
    // P4: FUNCTION + PARAMETER
    // P5: OBJECT + ENCAPSULATION
    // =====================================================
    static void tampilkanData(DataServis data) {
    System.out.println("\n=== DATA SERVIS ===");
    System.out.println("Plat            : " + data.getPlat());
    System.out.println("Keluhan         : " + data.getKeluhan());
    System.out.println("Service         : " + data.getService());
    System.out.println("Biaya Jasa      : Rp" + data.getJasa());
    System.out.println("Biaya Sparepart : Rp" + data.getSparepart());
}

    // =====================================================
    // P4: FUNCTION + PARAMETER + RETURN
    // =====================================================
    static double hitungTotal(double jasa, double sparepart) {
        return jasa + sparepart;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilihan;

        // P3: PERULANGAN
        do {

            menu();

            pilihan = input.nextInt();
            input.nextLine();

            // P3: PERCABANGAN
            switch (pilihan) {

                case 1:

                    // =================================================
                    // P5: OBJECT + ENCAPSULATION
                    // =================================================
                    DataServis data = new DataServis();

                    // P2: VARIABEL + TIPE DATA
                    // P5: SETTER
                    System.out.print("Plat Nomor: ");
                    data.setPlat(input.nextLine());

                    // P5: SETTER
                    System.out.print("Keluhan: ");
                    data.setKeluhan(input.nextLine());

                    // P5: SETTER
                    System.out.print("Service: ");
                    data.setService(input.nextLine());

                    // P5: SETTER
                    System.out.print("Biaya Jasa: ");
                    data.setJasa(input.nextDouble());

                    // P5: SETTER
                    System.out.print("Biaya Sparepart: ");
                    data.setSparepart(input.nextDouble());

                    // P4: FUNCTION + PARAMETER
                    // P5: OBJECT + ENCAPSULATION
                    tampilkanData(data);

                    // P4: FUNCTION + PARAMETER + RETURN
                    // P5: GETTER
                    double total = hitungTotal(
                        data.getJasa(),
                        data.getSparepart()
                    );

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