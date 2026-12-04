package P10.Quiz;

public class Herbivora extends Hewan {

    public Herbivora(String nama, int umur, String jenis,
                     String habitat, String keunikan) {
        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public void makan() {
        System.out.println("Makanan: Tumbuhan");
    }
}