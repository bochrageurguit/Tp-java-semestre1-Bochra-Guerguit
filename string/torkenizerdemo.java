import java.util.StringTokenizer;
public class torkenizerdemo {
    public static void main(String[] args) {
        String texte1 = "bonjour les  etudients,bienvennue en java!";
        StringTokenizer st1 = new StringTokenizer(texte1,",");
        System.out.println("decodage du texte en mots:");
        while(st1.hasMoreTokens()){
            System.out.println(st1.nextToken());
        }
        System.out.println("le texte principale est : "+texte1);
    }

    
}
