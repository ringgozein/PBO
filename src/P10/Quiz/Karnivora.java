package P10.Quiz;

public class Karnivora extends Hewan {

    public Karnivora(String nama, int umur, String jenis,
                     String habitat, String keunikan) {
        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public void makan() {
        System.out.println("Makanan: Daging");
    }
}