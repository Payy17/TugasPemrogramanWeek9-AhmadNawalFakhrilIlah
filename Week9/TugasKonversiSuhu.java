package Week9;

    import java.util.Scanner;


public class TugasKonversiSuhu {
    
    static double keFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    static double keKelvin(double c) {
        return c + 273.15;
    }

    static double keReamur(double c) {
        return c * 4 / 5;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan suhu Celcius: ");
        double c = in.nextDouble();

        System.out.println("Fahrenheit: " + keFahrenheit(c));
        System.out.println("Kelvin: " + keKelvin(c));
        System.out.println("Reamur: " + keReamur(c));

        in.close();
    }
}

