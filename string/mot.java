import java.util.*;

public class mot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez une phrase : ");
        String phrase = sc.nextLine().toLowerCase();
        String[] mots = phrase.split(" ");
        System.out.println("Nombre de mots : " + mots.length);
        for (String mot : mots) {
            System.out.println(mot);
        }
        for (int i = 0; i < mots.length; i++) {
            int cpt = 0;
            for (int j = 0; j < mots.length; j++) {
                if (mots[i].equals(mots[j])) cpt++;
            }
            System.out.println(mots[i] + " : " + cpt);
        }
        
    }
}
