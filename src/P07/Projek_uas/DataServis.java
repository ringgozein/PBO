
package P07.Projek_uas;

public class DataServis {

    private String plat;
    private String keluhan;
    private String service;
    private double jasa;
    private double sparepart;

    // Constructor
    public DataServis(String plat, String keluhan,
                      String service, double jasa,
                      double sparepart) {

        this.plat = plat;
        this.keluhan = keluhan;
        this.service = service;
        this.jasa = jasa;
        this.sparepart = sparepart;
    }

    // Getter
    public String getPlat() {
        return plat;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public String getService() {
        return service;
    }

    public double getJasa() {
        return jasa;
    }

    public double getSparepart() {
        return sparepart;
    }
}
