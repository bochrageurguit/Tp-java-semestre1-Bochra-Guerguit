import java.util.Scanner;
public class exercice4 {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n;
    System.out.println("entrer un entier positif:");
    n=sc.nextInt(); 
    long fact =1;
    int i=1;
    if(n < 0){
   System.out.println("entrer un entier positif:");
      }
      do{
         fact=fact *i;i++;
      }while (i<=n);
      System.out.println(n+"! ="+fact);
    }


   }
    

