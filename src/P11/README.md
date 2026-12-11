JAWABAN SOAL 1 2 3 4 5
 
Soal 1

package P11.Quis;

public class Soal_1 {
    public static void main(String[] args) {
        int[]  angka = {10, 20, 30,};
        try {
            System.out.println(" A ");
            System.out.println(angka[3]);
            System.out.println(" B ");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(" C ");
        }finally {
            System.out.println(" D ");
        }
        System.out.println(" E ");
    }
}

HASIL OUTPUT
A
B
C
D
E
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

PENJELASAN SOAL 3
Pada soal ini kita membuat program untuk memasukkan umur pengguna. Program menggunakan try-catch untuk menangani kesalahan saat pengguna memasukkan data. Jika pengguna memasukkan huruf atau input selain angka, maka akan muncul pesan "Harus berupa angka!". Setelah itu, program meminta pengguna memasukkan umur kembali sampai input yang dimasukkan benar. Jika input berupa angka, maka umur akan ditampilkan dan program selesai.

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

PENJELASAN SOAL 4
Pada soal ini kita membuat program untuk melakukan penarikan saldo. Jika jumlah penarikan kurang dari atau sama dengan 0 maka program akan menampilkan pesan jumlah penarikan harus lebih dari 0. Jika jumlah penarikan lebih besar dari saldo maka akan muncul pesan saldo tidak mencukupi.

Throw digunakan untuk melempar error ketika terjadi kesalahan, sedangkan throws digunakan untuk memberitahu bahwa method bisa menghasilkan error. Kemudian try-catch digunakan untuk menangkap error agar program bisa menampilkan pesan kesalahan tersebut.

SOAL 5 

Source Code 
package P11.Quis;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        while (true) {
            try {
                System.out.print("Masukan angka pertama: ");
                int a = sc.nextInt();

                System.out.print("Masukan angka kedua: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil );
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Angka tidak boleh dibagi 0!");
                sc.nextLine();
            }finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
        sc.close();
    }
}
    HASIL OUTPUT
    Masukan angka pertama: 10
Masukan angka kedua: 0
Angka tidak boleh dibagi 0!
--- Proses pengecekan selesai ---
Masukan angka pertama: 20
Masukan angka kedua: 2
Hasil pembagian: 10
--- Proses pengecekan selesai ---


penjelasan 
Pada soal ini kita membuat program untuk melakukan penarikan saldo. Jika jumlah penarikan kurang dari atau sama dengan 0 maka program akan menampilkan pesan jumlah penarikan harus lebih dari 0. Jika jumlah penarikan lebih besar dari saldo maka akan muncul pesan saldo tidak mencukupi.
Throw digunakan untuk melempar error ketika terjadi kesalahan, sedangkan throws digunakan untuk memberitahu bahwa method bisa menghasilkan error. Kemudian try-catch digunakan untuk menangkap error agar program bisa menampilkan pesan kesalahan tersebut.
