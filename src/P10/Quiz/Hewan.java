package P10.Quiz;

public abstract class Hewan {

    protected String nama;
    protected int umur;
    protected String jenis;
    protected String habitat;
    protected String keunikan;

    // Constructor
    public Hewan(String nama, int umur, String jenis,
                 String habitat, String keunikan) {
        this.nama = nama;
        this.umur = umur;
        this.jenis = jenis;
        this.habitat = habitat;
        this.keunikan = keunikan;
    }

    // Menampilkan informasi hewan
    public void info() {
        System.out.println("Nama     : " + nama);
        System.out.println("Umur     : " + umur);
        System.out.println("Jenis    : " + jenis);
        System.out.println("Habitat  : " + habitat);
        System.out.println("Keunikan : " + keunikan);
    }

    // Method yang akan di-override
    public abstract void makan();
}