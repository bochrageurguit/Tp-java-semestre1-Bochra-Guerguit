import java.util.Scanner;

public class Exercice4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius, kelvin;

        System.out.print("Donner la température en Celsius : ");
        celsius = input.nextDouble();

        kelvin = celsius + 273.15;

        System.out.println("La température en Kelvin est : " + kelvin);
    }
}
