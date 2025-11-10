import java.util.Scanner;

public class coordonnees {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Veuillez saisir vos coordonnées séparées par des virgules :");
        System.out.println("(Nom,Prénom,CIN,Date de naissance,Ville d'origine,Spécialité du bac,Année du bac)");
        
        String ligne = sc.nextLine();
        String[] infos = ligne.split(",");

        System.out.println("----- Vos coordonnées -----");
        System.out.println("Votre nom est : " + infos[0]);
        System.out.println("Votre prénom est : " + infos[1]);
        System.out.println("Votre numéro de CIN est : " + infos[2]);
        System.out.println("Votre date de naissance est : " + infos[3]);
        System.out.println("Votre ville d'origine est : " + infos[4]);
        System.out.println("Votre spécialité du bac est : " + infos[5]);
        System.out.println("Vous avez obtenu votre bac en : " + infos[6]);
    }
}