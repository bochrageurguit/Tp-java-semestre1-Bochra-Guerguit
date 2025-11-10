import java.util.Scanner;
public class exercice3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch ,ch2 ;int i;
        System.out.println("donner un caracter");
        ch=sc.nextLine();
        ch2="";
        for(i=ch.length()-1;i>=0;i--){
            ch2 = ch2 +
            ch.charAt(i);}
            System.out.println("mot inverse:" +ch2);



        
    }
}
