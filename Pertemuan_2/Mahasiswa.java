package Pertemuan_2;

import java.util.Scanner;

public class Mahasiswa {

    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    // Constructor
    Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    // Getter
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    // Setter + validasi
    public void setNilaiTugas(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiTugas = nilai;
        } else {
            System.out.println("Nilai tugas harus 0 - 100!");
            nilaiTugas = 0;
        }
    }

    public void setNilaiUTS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUTS = nilai;
        } else {
            System.out.println("Nilai UTS harus 0 - 100!");
            nilaiUTS = 0;
        }
    }

    public void setNilaiUAS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUAS = nilai;
        } else {
            System.out.println("Nilai UAS harus 0 - 100!");
            nilaiUAS = 0;
        }
    }

    // Menghitung nilai akhir
    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.3) +
               (nilaiUTS * 0.3) +
               (nilaiUAS * 0.4);
    }

    // Menentukan status
    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Main
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nilai Tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Masukkan Nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS: ");
        double uas = input.nextDouble();

        // Membuat object
        Mahasiswa mhs = new Mahasiswa(
            nim, nama, tugas, uts, uas
        );

        // Output
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("NIM          : " + mhs.getNim());
        System.out.println("Nama         : " + mhs.getNama());
        System.out.println("Nilai Tugas  : " + mhs.getNilaiTugas());
        System.out.println("Nilai UTS    : " + mhs.getNilaiUTS());
        System.out.println("Nilai UAS    : " + mhs.getNilaiUAS());
        System.out.println("Nilai Akhir  : " + mhs.hitungNilaiAkhir());
        System.out.println("Status       : " + mhs.tentukanStatus());

        input.close();
    }
}

soal 2