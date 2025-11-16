import java.util.Scanner;

public class Exercice3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int x, y;

        System.out.print("Donner x : ");
        x = input.nextInt();

        System.out.print("Donner y : ");
        y = input.nextInt();
        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("Après permutation : x = " + x + " , y = " + y);
    }
}
