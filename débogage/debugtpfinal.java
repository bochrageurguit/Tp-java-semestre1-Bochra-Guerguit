import java.util.Scanner;
public class debugtpfinal {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in); 
     System.out.println("ecrire une phrase:");
     String phrase = sc.nextLine();
     String[]mots=phrase.split("\\s+");
     int nbrMots = mots.length;
     int nbrVoyelles=0;
     String voyelles="aeiouyAEIOUY";
     int nbrvoyelles=0;
     for(int i = 0; i < phrase.length();i++){
        char c =phrase.charAt(i);
         if (voyelles.indexOf(c)!=-1) {
            nbrVoyelles++; }
        }
        String motspluslong="";
        for(String mot :mots){
            if(mot.length()>motspluslong.length()){
                motspluslong=mot;
            }
        }
        System.out.println("nombre de mots : " + nbrMots);
        System.out.println("nombre de voyelles : " + nbrVoyelles);
        System.out.println("le mot le plus long : " + motspluslong);


    }
    
}
