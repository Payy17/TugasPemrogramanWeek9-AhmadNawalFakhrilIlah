package Week9;

    import java.util.Scanner;

public class TugasLuasKelilingPersegiPanjang {


    static double hitungLuas(double p, double l) {
        return p * l;
    }

    static double hitungKeliling(double p, double l) {
        return 2 * (p + l);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        double p = in.nextDouble();
        System.out.print("Masukkan lebar: ");
        double l = in.nextDouble();

        double luas = hitungLuas(p, l);
        double keliling = hitungKeliling(p, l);

        System.out.println("Luas: " + luas);
        System.out.println("Keliling: " + keliling);

        in.close();
    }
}






