import java.util.Scanner;
public class exercice2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch; char car ;int i,nb=0;
        do{
        System.out.println("ecrire une chaine");
        ch=sc.nextLine();
        }
        while(ch.length()>20);
    
          System.out.println("donner un caracter");
        car=sc.next().charAt(0);
        for(i=0;i<ch.length();i++){
            if(ch.charAt(i)==car){
                nb++;}}
                System.out.println(car+" est repeter "+nb+"foix");
                
            }}


        
        



        
    

