import java.util.Scanner;
public class exercice5 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
         int n; int m;
        System.out.println("saisir un entier entre 1et 12:");
        m=sc.nextInt();
        while (m<1||m>12); 
        switch (m) {
            case 1,3,5,7,8,10,12: System.out.println("nombre de jour =31");
                break;
            case 4,6,9,11:System.out.println("nombre de jour =30");
                break;
            default:System.out.println("donner un annee:");
            n=sc.nextInt();
            if(n%400==0){
                System.out.println("nombre dejour== =29");
            }else{
                 System.out.println("nombre dejour== =28"); 
            }
            
             
            if (m<1||m>12) {
                System.out.println("impossible,ce mois n?exicte pas");

                
            }                             
            break;
        }
            
        






}}
