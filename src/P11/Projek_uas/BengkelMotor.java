
package P11.Projek_uas;

import java.util.Scanner;

public class BengkelMotor {

    static Scanner input = new Scanner(System.in);

    // Tempat menyimpan semua konsumen
    static DataServis[] data = new DataServis[100];

    // Tempat menyimpan konsumen yang sedang dikerjakan
    static DataServis[] sedangServis = new DataServis[3];

    static String[] mekanik = {"Ringgo", "Ardi", "Akew"};

    static int jumlah = 0;
    static int nomorAntrian = 1;

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n=== BENGKEL MOTOR ===");
            System.out.println("1. Input Konsumen");
            System.out.println("2. Lihat Mekanik");
            System.out.println("3. Selesaikan Servis");
            System.out.println("4. Riwayat");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");

            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                inputKonsumen();
            } else if (pilihan == 2) {
                lihatMekanik();
            } else if (pilihan == 3) {
                selesaiServis();
            } else if (pilihan == 4) {
                riwayat();
            } else if (pilihan == 5) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 5);
    }

    // Input data konsumen
    static void inputKonsumen() {

        if (jumlah >= data.length) {
            System.out.println("Data konsumen sudah penuh!");
            return;
        }

        System.out.print("Plat motor: ");
        String plat = input.nextLine();

        System.out.print("Jenis motor: ");
        String motor = input.nextLine();

        System.out.print("Keluhan: ");
        String keluhan = input.nextLine();

        System.out.print("Telepon: ");
        String telepon = input.nextLine();

        System.out.println("1. Servis Ringan");
        System.out.println("2. Servis Berat");
        System.out.print("Kategori: ");
        int kategori = input.nextInt();

        if (kategori != 1 && kategori != 2) {
            System.out.println("Kategori salah!");
            input.nextLine();
            return;
        }

        System.out.print("Biaya jasa: ");
        double jasa = input.nextDouble();

        System.out.print("Sparepart: ");
        double sparepart = input.nextDouble();

        System.out.print("Biaya tambahan: ");
        double tambahan = input.nextDouble();
        input.nextLine();

        DataServis pelanggan;

        // Polymorphism
        if (kategori == 1) {
            pelanggan = new ServisRingan(
                nomorAntrian, plat, motor, keluhan,
                telepon, jasa, sparepart, tambahan
            );

        } else {
            pelanggan = new ServisBerat(
                nomorAntrian, plat, motor, keluhan,
                telepon, jasa, sparepart, tambahan
            );
        }

        data[jumlah] = pelanggan;
        jumlah++;
        nomorAntrian++;

        // Menampilkan hasil polymorphism
        tampilkanPolymorphism(pelanggan);

        // Membagi konsumen ke mekanik kosong
        masukkanKeMekanik();

        System.out.println("Antrian: " + pelanggan.getNomor());
        System.out.println("Status: " + pelanggan.getStatus());
    }

    // Contoh penggunaan polymorphism
    static void tampilkanPolymorphism(DataServis pelanggan) {

        System.out.println("\n=== POLYMORPHISM ===");
        System.out.println("Kategori Servis: "
                + pelanggan.getKategori());
    }

    // Mengisi mekanik yang kosong
    static void masukkanKeMekanik() {

        for (int i = 0; i < 3; i++) {

            if (sedangServis[i] == null) {

                for (int j = 0; j < jumlah; j++) {

                    if (data[j].getStatus().equals("Menunggu")) {

                        sedangServis[i] = data[j];

                        data[j].setStatus("Sedang Servis");
                        data[j].setMekanik(mekanik[i]);

                        System.out.println("Antrian "
                                + data[j].getNomor()
                                + " dikerjakan " + mekanik[i]);

                        break;
                    }
                }
            }
        }
    }

    // Melihat status mekanik
    static void lihatMekanik() {

        System.out.println("\n=== STATUS MEKANIK ===");

        for (int i = 0; i < 3; i++) {

            System.out.print(mekanik[i] + " : ");

            if (sedangServis[i] == null) {
                System.out.println("Kosong");
            } else {
                System.out.println("Antrian "
                        + sedangServis[i].getNomor()
                        + " - " + sedangServis[i].getKategori());
            }
        }
    }

    // Menyelesaikan pekerjaan mekanik
    static void selesaiServis() {

        lihatMekanik();

        System.out.print("Pilih mekanik (1-3): ");
        int pilihan = input.nextInt();
        input.nextLine();

        if (pilihan < 1 || pilihan > 3) {
            System.out.println("Pilihan salah!");
            return;
        }

        int indeks = pilihan - 1;

        if (sedangServis[indeks] == null) {
            System.out.println("Mekanik kosong!");
            return;
        }

        DataServis pelanggan = sedangServis[indeks];

        pelanggan.setStatus("Selesai");

        sedangServis[indeks] = null;

        System.out.println("Antrian "
                + pelanggan.getNomor() + " selesai!");

        // Mengisi mekanik dengan konsumen berikutnya
        masukkanKeMekanik();
    }

    // Menampilkan semua riwayat
    static void riwayat() {

        System.out.println("\n=== RIWAYAT SERVIS ===");

        if (jumlah == 0) {
            System.out.println("Belum ada konsumen.");
            return;
        }

        for (int i = 0; i < jumlah; i++) {
            data[i].tampilkanData();
        }

        System.out.println("\nJumlah konsumen: " + jumlah);
    }
}
