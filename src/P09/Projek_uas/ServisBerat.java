
package P09.Projek_uas;

public class ServisBerat extends DataServis {

    // Memanggil constructor dari kelas induk
    public ServisBerat(int nomor, String plat, String motor,
            String keluhan, String telepon,
            double jasa, double sparepart, double tambahan) {

        super(nomor, plat, motor, keluhan, telepon,
                jasa, sparepart, tambahan);
    }

    // Mengubah kategori dari kelas induk
    @Override
    public String getKategori() {
        return "Servis Berat";
    }
}
