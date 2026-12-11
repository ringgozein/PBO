
package P10.Projek_uas;

public class ServisRingan extends DataServis {

    // Constructor memanggil constructor kelas induk
    public ServisRingan(int nomor, String plat, String motor,
            String keluhan, String telepon,
            double jasa, double sparepart, double tambahan) {

        super(nomor, plat, motor, keluhan, telepon,
                jasa, sparepart, tambahan);
    }

    // Override method dari kelas induk
    @Override
    public String getKategori() {
        return "Servis Ringan";
    }
}
