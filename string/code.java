import java.util.Scanner;
public class code {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        String ch; 
         do{
        System.out.println("ecrire une chaine");
        ch=sc.nextLine();
      }
        while(ch.length()>30);
        String  res = "";
        for (int i = 0; i < ch.length(); i++) {
            char c = ch.charAt(i);

            if (c >= 'a' && c <= 'z') {         
                c = (char) ('a' + (c - 'a' + 3) );
            } else if (c >= 'A' && c <= 'Z') {  
                c = (char) ('A' + (c - 'A' + 3) );
            }

                    res += c;
        }

        System.out.println("Chaîne codée : " + res);
    }
}
