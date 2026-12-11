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
