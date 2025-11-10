import java.util.Scanner;
public class saisibuffer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("veuillez saisir une phrase: ");
        String ch2 = sc.nextLine();
        StringBuffer ch =new StringBuffer(ch2);
        System.out.println("le continu de stringbuffer est: " +ch);
        
    }
    
}
