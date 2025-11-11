import java.util.Scanner;
import java.util.Scanner;
public class debugexercice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.println("entrer un nombre entier : ");
        int n = sc.nextInt();
        int somme = 0;
        for(int i = 1; i <= n; i++);{
            somme = somme + n;
        }
        System.out.println("la somme des entiers de 1 a" + n +"est : "+somme);
        sc.close();
    }
    
}
