import java.util.Scanner;

public class soal7 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan nilai ujian");
        int ujian = s.nextInt();

        System.out.println("Masukkan persentase kehadiran (bilangan bulat)");
        int kehadiran = s.nextInt();

        if (ujian >= 70 && kehadiran >= 80) {
            System.out.println("Siswa lulus");
        } else {
            System.out.println("Siswa gagal");
        }
        s.close();
    }

}
