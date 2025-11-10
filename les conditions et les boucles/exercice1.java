import java.util.Scanner; 
public class exercice1 {
public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
    int x;
    System.out.println("donner x");
    x=sc.nextInt();
    if(x<=0){
        System.out.println("glace");
    } 
    if(0<x & x<=100) {
        System.out.println("eau");
        
    }
    else if(x>100) {
        System.out.println("vapeur");
        
    }
        
    


}
    
}
