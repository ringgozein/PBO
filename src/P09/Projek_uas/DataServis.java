
package P09.Projek_uas;

public class DataServis {
    private int nomor;
    private String plat, motor, keluhan, telepon;
    private String mekanik, status;
    private double jasa, sparepart, tambahan;

    // Constructor untuk menyimpan data konsumen
    public DataServis(int nomor, String plat, String motor,
            String keluhan, String telepon,
            double jasa, double sparepart, double tambahan) {

        this.nomor = nomor;
        this.plat = plat;
        this.motor = motor;
        this.keluhan = keluhan;
        this.telepon = telepon;
        this.jasa = jasa;
        this.sparepart = sparepart;
        this.tambahan = tambahan;

        mekanik = "-";
        status = "Menunggu";
    }

    // Method kategori, nantinya diubah oleh kelas anak
    public String getKategori() {
        return "Servis Umum";
    }

    // Menghitung semua biaya
    public double hitungTotal() {
        return jasa + sparepart + tambahan;
    }

    public int getNomor() {
        return nomor;
    }

    public String getMekanik() {
        return mekanik;
    }

    public String getStatus() {
        return status;
    }

    public void setMekanik(String mekanik) {
        this.mekanik = mekanik;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Menampilkan data konsumen
    public void tampilkanData() {
        System.out.println("\n--- DATA SERVIS ---");
        System.out.println("Antrian  : " + nomor);
        System.out.println("Plat     : " + plat);
        System.out.println("Motor    : " + motor);
        System.out.println("Keluhan  : " + keluhan);
        System.out.println("Kategori : " + getKategori());
        System.out.println("Mekanik  : " + mekanik);
        System.out.println("Telepon  : " + telepon);
        System.out.println("Status   : " + status);
        System.out.println("Total    : Rp" + hitungTotal());
    }
}
