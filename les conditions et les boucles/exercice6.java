import java.util.Scanner;
public class exercice6 {
    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        int l; int i; int j;
        System.out.println("saisir le nombre de lignes:");
        l=SC.nextInt(); 
        for(i=1;i<=l;i++){
            for(j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        

        }
        
        
    }
    
}
