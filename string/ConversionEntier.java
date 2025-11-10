import java.util.Scanner;
public class ConversionEntier {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch ; int nb;
        System.out.print("ecrire un entier: ");
        nb = sc.nextInt(); 
        ch = String.valueOf(nb); 
        System.out.println("La chaîne correspondante est : " + ch);
    }
}
    
    

