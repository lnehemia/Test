import java.util.Scanner;

public class soal9 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan IPK (Gunakan titik '.' untuk desimal)");
        double IPK = s.nextDouble();

        System.out.println("Memiliki prestasi luar akademik minimal 1 penghargaan (Ya/Tidak)");
        String prestasi = s.next() + s.nextLine();

        int nolsatu;

        if (prestasi.equalsIgnoreCase("ya")) {
            nolsatu = 1;
        } else {
            nolsatu = 0;
        }

        if (IPK >= 3.5 && nolsatu == 1) {
            System.out.println("Siswa memenuhi syarat untuk beasiswa");
        } else {
            System.out.println("Siswa tidak memenuhi syarat untuk beasiswa");
        }
        s.close();
    }
}
