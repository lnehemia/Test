import java.util.Scanner;

public class soal6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan ukuran tabel");
        int tabel = s.nextInt();
        System.out.println("Berapa kali ingin ditampilkan");
        int ulang = s.nextInt();

        for (int a = 1; a <= ulang; a++) {
            for (int i = 1; i <= tabel; i++) {
                for (int j = 1; j <= tabel; j++) {
                    if (i % 2 == 0 && j % 2 != 0 || i % 2 != 0 && j % 2 == 0) {
                        System.out.print("0");
                    } else if (j <= 3 && j % 2 != 0 && i % 2 != 0 || j <= 3 && i % 2 == 0 && j % 2 == 0) {
                        System.out.print("+");
                    } else {
                        System.out.print("X");
                    }
                }
                System.out.println("");
            }
            System.out.println();
        }
        s.close();
    }
}