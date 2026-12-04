package P10.Quiz;

public class Omnivora extends Hewan {

    public Omnivora(String nama, int umur, String jenis,
                    String habitat, String keunikan) {
        super(nama, umur, jenis, habitat, keunikan);
    }

    @Override
    public void makan() {
        System.out.println("Makanan: Tumbuhan dan daging");
    }
}