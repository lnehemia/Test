import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan ukuran tabel");
        int tabel = s.nextInt();

        for (int i = 1; i <= tabel; i++) {
            for (int j = 1; j <= tabel; j++) {
                System.out.print("X");
            }
            System.out.println("");
        }
        s.close();
    }

}
