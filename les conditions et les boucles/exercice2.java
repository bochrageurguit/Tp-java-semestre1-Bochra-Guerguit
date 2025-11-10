import java.util.Scanner;
public class exercice2 {
    public static void main(String[] args){
        Scanner SC=new Scanner(System.in);
        int n;
        do{
        System.out.println("donner n");
         n=SC.nextInt(); 
        }
    while(n>12 || n<1);
    switch (n) {
        case 12, 1, 2 :System.out.println("hiver");
            break;
        case 3, 4, 5 :System.out.println("printemps");
            break;
        case 6, 7, 8:System.out.println("été");
            break;
        default:System.out.println("autome");
    }

    
    
}}
