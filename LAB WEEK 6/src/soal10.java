import java.util.Scanner;

public class soal10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan hari lahir: ");
        int hari = s.nextInt();
        System.out.println();

        System.out.print("Masukkan bulan lahir: ");
        int bulan = s.nextInt();
        System.out.println();

        System.out.print("Masukkan tahun lahir (diatas 1928): ");
        int tahun = s.nextInt();
        System.out.println();

        if (tahun >= 1928 && tahun <= 1945) {
            System.out.println("Generasi: Silent Generation");
        } else if (tahun >= 1946 && tahun <= 1964) {
            System.out.println("Generasi: Baby Boomers");
        } else if (tahun >= 1965 && tahun <= 1980) {
            System.out.println("Generasi: Generation X");
        } else if (tahun >= 1981 && tahun <= 1996) {
            System.out.println("Generasi: Millenials");
        } else if (tahun >= 1997 && tahun <= 2012) {
            System.out.println("Generasi: Generation Z");
        } else if (tahun >= 2013) {
            System.out.println("Generasi: Generation Alpha");
        }


        switch (bulan) {
            case 1:
                if (hari >= 1 && hari <= 19) {
                    System.out.println("Zodiak: Capricorn");
                    System.out.println("Jodoh anda adalah: Pisces");
                } else if (hari >= 20 && hari <= 31) {
                    System.out.println("Zodiak: Aquarius");
                    System.out.println("Jodoh anda adalah: Aries");
                }
                break;

            case 2:
                if (hari >= 1 && hari <= 18) {
                    System.out.println("Zodiak: Aquarius");
                    System.out.println("Jodoh anda adalah: Aries");
                } else if (hari >= 19 && hari <= 29) {
                    System.out.println("Zodiak: Pisces");
                    System.out.println("Jodoh anda adalah: Capricorn");
                }
                break;

            case 3:
                if (hari >= 1 && hari <= 20) {
                    System.out.println("Zodiak: Pisces");
                    System.out.println("Jodoh anda adalah: Capricorn");
                } else if (hari >= 21 && hari <= 31) {
                    System.out.println("Zodiak: Aries");
                    System.out.println("Jodoh anda adalah: Aquarius");
                }
                break;

            case 4:
                if (hari >= 1 && hari <= 19) {
                    System.out.println("Zodiak: Aries");
                    System.out.println("Jodoh anda adalah: Aquarius");
                } else if (hari >= 20 && hari <= 30) {
                    System.out.println("Zodiak: Taurus");
                    System.out.println("Jodoh anda adalah: Scorpio");
                }
                break;

            case 5:
                if (hari >= 1 && hari <= 20) {
                    System.out.println("Zodiak: Taurus");
                    System.out.println("Jodoh anda adalah: Scorpio");
                } else if (hari >= 20 && hari <= 31) {
                    System.out.println("Zodiak: Gemini");
                    System.out.println("Jodoh anda adalah: Libra");
                }
                break;

            case 6:
                if (hari >= 1 && hari <= 20) {
                    System.out.println("Zodiak: Gemini");
                    System.out.println("Jodoh anda adalah: Libra");
                } else if (hari >= 21 && hari <= 30) {
                    System.out.println("Zodiak: Cancer");
                    System.out.println("Jodoh anda adalah: Virgo");
                }
                break;

            case 7:
                if (hari >= 1 && hari <= 22) {
                    System.out.println("Zodiak: Cancer");
                    System.out.println("Jodoh anda adalah: Virgo");
                } else if (hari >= 23 && hari <= 31) {
                    System.out.println("Zodiak: Leo");
                    System.out.println("Jodoh anda adalah: Sagittarius");
                }
                break;

            case 8:
                if (hari >= 1 && hari <= 23) {
                    System.out.println("Zodiak: Leo");
                    System.out.println("Jodoh anda adalah: Sagittarius");
                } else if (hari >= 24 && hari <= 31) {
                    System.out.println("Zodiak: Virgo");
                    System.out.println("Jodoh anda adalah: Cancer");
                }
                break;

            case 9:
                if (hari >= 1 && hari <= 22) {
                    System.out.println("Zodiak: Virgo");
                    System.out.println("Jodoh anda adalah: Cancer");
                } else if (hari >= 23 && hari <= 30) {
                    System.out.println("Zodiak: Libra");
                    System.out.println("Jodoh anda adalah: Gemini");
                }
                break;

            case 10:
                if (hari >= 1 && hari <= 22) {
                    System.out.println("Zodiak: Libra");
                    System.out.println("Jodoh anda adalah: Gemini");
                } else if (hari >= 23 && hari <= 31) {
                    System.out.println("Zodiak: Scorpio");
                    System.out.println("Jodoh anda adalah: Taurus");
                }
                break;

            case 11:
                if (hari >= 1 && hari <= 21) {
                    System.out.println("Zodiak: Scorpio");
                    System.out.println("Jodoh anda adalah: Taurus");
                } else if (hari >= 21 && hari <= 30) {
                    System.out.println("Zodiak: Sagittarius");
                    System.out.println("Jodoh anda adalah: Leo");
                }
                break;

            case 12:
                if (hari >= 1 && hari <= 22) {
                    System.out.println("Zodiak: Sagittarius");
                    System.out.println("Jodoh anda adalah: Leo");
                } else if (hari >= 23 && hari <= 31) {
                    System.out.println("Zodiak: Capricorn");
                    System.out.println("Jodoh anda adalah: Pisces");
                }
                break;
        }
        s.close();
    }

}
