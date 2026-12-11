package P05.Projek_uas;

public class DataServis {

    // =====================================================
    // P5: ENCAPSULATION
    // =====================================================

    // P5: Attribute dibuat private
    private String plat;
    private String keluhan;
    private String service;
    private double jasa;
    private double sparepart;

    // P5: Setter
    public void setPlat(String plat) {
        this.plat = plat;
    }

    // P5: Getter
    public String getPlat() {
        return plat;
    }

    // P5: Setter
    public void setKeluhan(String keluhan) {
        this.keluhan = keluhan;
    }

    // P5: Getter
    public String getKeluhan() {
        return keluhan;
    }

    // P5: Setter
    public void setService(String service) {
        this.service = service;
    }

    // P5: Getter
    public String getService() {
        return service;
    }

    // P5: Setter
    public void setJasa(double jasa) {
        this.jasa = jasa;
    }

    // P5: Getter
    public double getJasa() {
        return jasa;
    }

    // P5: Setter
    public void setSparepart(double sparepart) {
        this.sparepart = sparepart;
    }

    // P5: Getter
    public double getSparepart() {
        return sparepart;
    }
}