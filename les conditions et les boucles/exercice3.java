import java.util.Scanner;
public class exercice3{ 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int x;
        do{
        System.out.println("donner un nombre entre 1 et 10:");
        x = sc.nextInt();
        if(x<1 || x>10 ){
            System.out.println("nommbre non valide");
        }
    } while(x<1||x>10);
    System.out.println("table de multiplication de"+ x);
    for(int i=1; i<=10;i++){
        System.out.printf("|%d*%2d=%2d%n ,n ,i, n*i");
    } }}



        

    



    

