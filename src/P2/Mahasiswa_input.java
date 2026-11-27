package Pertemuan_2;

import java.util.Scanner;

public class Mahasiswa {

    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    
    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    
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

    
    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <= 100) {
            this.nilaiTugas = nilaiTugas;
        } else {
            System.out.println("Nilai tugas harus 0 - 100!");
            this.nilaiTugas = 0;
        }
    }

    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <= 100) {
            this.nilaiUTS = nilaiUTS;
        } else {
            System.out.println("Nilai UTS harus 0 - 100!");
            this.nilaiUTS = 0;
        }
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <= 100) {
            this.nilaiUAS = nilaiUAS;
        } else {
            System.out.println("Nilai UAS harus 0 - 100!");
            this.nilaiUAS = 0;
        }
    }

    
    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.30)
             + (nilaiUTS * 0.30)
             + (nilaiUAS * 0.40);
    }

  
    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== DATA MAHASISWA ===");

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

        
        Mahasiswa mhs = new Mahasiswa(
            nim,
            nama,
            tugas,
            uts,
            uas
        );

        
        System.out.println("\n=== HASIL NILAI ===");
        System.out.println("NIM         : " + mhs.getNim());
        System.out.println("Nama        : " + mhs.getNama());
        System.out.println("Nilai Tugas : " + mhs.getNilaiTugas());
        System.out.println("Nilai UTS   : " + mhs.getNilaiUTS());
        System.out.println("Nilai UAS   : " + mhs.getNilaiUAS());
        System.out.println("Nilai Akhir : " + mhs.hitungNilaiAkhir());
        System.out.println("Status      : " + mhs.tentukanStatus());

        input.close();
    }
}