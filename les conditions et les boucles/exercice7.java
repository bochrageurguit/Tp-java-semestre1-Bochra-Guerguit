import java.util.Scanner;
public class exercice7 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int n;
         System.out.println("donner un entier non nulle:");
         n=sc.nextInt();
         if(n==0){
            System.out.println("le nombre est nulle");
         }else if(n%2==0){
            System.out.println("le nombre est paire:");
         }else{
            System.out.println("le nombre est impaire");
         }
    }
    
}
