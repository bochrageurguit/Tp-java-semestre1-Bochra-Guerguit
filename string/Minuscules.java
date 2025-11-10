import java.util.Scanner;

public class Minuscules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch; int nb;
        nb=0;
         System.out.print("Saisir un texte (max 50 caractères) : ");
        ch = sc.nextLine();

        // Vérifier la longueur
        if (ch.length() > 50) {
            System.out.println("Le texte dépasse 50 caractères !");
        } else {
            // Parcourir chaque caractère
            for (int i = 0; i < ch.length(); i++) {
                char c = ch.charAt(i);
                // Vérifier si le caractère est une lettre minuscule
                if (c >= 'a' && c <= 'z') {
                    nb ++;
                }
            }

            // Afficher le résultat
            System.out.println("Nombre de lettres minuscules : " + nb);
        }
    }
}
