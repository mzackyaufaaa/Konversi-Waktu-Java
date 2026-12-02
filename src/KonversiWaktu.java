import java.util.Scanner;
import java.util.Locale;

public class KonversiWaktu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        double jam, detik, menit;

        System.out.println(" Input Jam : ");
        jam = input.nextDouble();

        menit = jam * 60;
        detik = jam * 3600;

        System.out.println(jam + " Jam, " + menit + " Menit, " + detik + " Detik");

    }
}
