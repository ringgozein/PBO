package Contoh;

import java.util.Scanner;

public class LiveCoding {

    static void menu() {
        system.out.println{("\n=== BENGKEL MOTOR ===");
        System.out.println("1. Servis Motor");
        System.out.println("2. Keluar");
        }

    static void tampilkanData(String plat, String keluhan, String service) {
        System.out.println("\n=== DATA SERVIS ===");
        System.out.println("Plat    : " + plat);
        System.out.println("Keluhan : " + keluhan);
        System.out.println("Service : " + service);

    }

    static double hitungTotal(double jasa, double sparepart) {
        return jasa + sparepart;
    }

    public static void main(string[] args){

        Scanner input = new Scanner(System.in);
        int pilhan;

        do{

            menu();
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Plat Nomor: ");
                    string plat = input.nextLine();

                    System.out.print("keluhan: ");
                    String keluhan = input.nextLine()

                    System.out.print("Service: ");
                    String service = input.nextline();

                    System.out.print("Biaya Jasa: ");
                    double jasa = input.nextDouble();

                    System.out.print("Biaya Sparepart: ");
                    double sparepart = input.nextDouble()

                    TampilkanData(plat, keluhan, service);
                    double total = hitungTotal(jasa, sparepart);
                    System.out.println("Total Biaya: " + total);

                    break;
                case 2:
                    System.out.println("Terima kasih telah menggunakan layanan kami.");
                    break;
                default:
                    System.out.println("Pilihan tidak Tersedia Silakan pilih menu yang tersedia.");
                    break;
            }
        }while (pilihan != 2);

        input.close();
    }
    
}
}
    

    
    