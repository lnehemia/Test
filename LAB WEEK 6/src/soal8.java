import java.util.Scanner;

public class soal8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Masukkan total belanja (Ex: 500.000)");
        float belanja = s.nextFloat();

        System.out.println("Apakah anggota VIP (Ya/Tidak)");
        String VIP = s.next();

        int nolsatu;
        double totalbayar;

        if (VIP.equalsIgnoreCase("ya")) {
            nolsatu = 1;
        } else {
            nolsatu = 0;
        }

        if (belanja >= 500) {
            if (nolsatu == 1) {
                System.out.println("Diskon 15%");
                totalbayar = 0.85 * belanja;
                System.out.println("Total bayar: " + totalbayar + "00");
            } else {
                System.out.println("Diskon 10%");
                totalbayar = 0.9 * belanja;
                System.out.println("Total bayar: " + totalbayar + "00");
            }
        } else {
            System.out.println("Diskon 0");
            totalbayar = belanja;
            System.out.println("Total bayar: " + totalbayar + "00");
        }
        s.close();
    }

}
