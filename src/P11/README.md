JAWABAN SOAL 1 2 3 4 5
 
Soal 1
Output yang muncul adalah A, C, D, dan E.
Kenapa huruf B tidak muncul? Karena indeks array dimulai dari 0, jadi angka 10 ada di indeks 0, angka 20 di indeks 1, dan angka 30 di indeks 2. Sedangkan program meminta angka pada indeks 3, yang mana indeks tersebut tidak tersedia. Jadi terjadi error dan langsung masuk ke bagian catch sehingga huruf C muncul. Laluu finally tetap dijalankan dan menampilkan huruf D, lalu program melanjutkan ke huruf E.

Soal 2 
1.ArithmeticException, karena program melakukan pembagian angka dengan 0, sedangkan angka tidak bisa dibagi dengan 0.

2.NullPointerExceptio,karena variabel nama masih kosong atau null tetapi program meminta panjang dari nama tersebut.

3.NumberFormatException,karena program meminta mengubah tulisan "sepuluh" menjadi angka, sedangkan tulisan tersebut bukan angka.

4.ArrayIndexOutOfBoundsException, karena data array hanya memiliki 2 isi yaitu indeks 0 dan 1, tetapi program meminta data pada indeks 5.


Soal 3
package P11.Quis;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal_3 {


public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}
}


Soal 4
package P11.Quis;

public class Soal_4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

Hasil Output 
   Error: Saldo tidak mencukupi