import java.util.Scanner;
public class exercice1 {
     public static int lecteur() {
        int n;
        Scanner SC=new Scanner(System.in);
        do{
        System.out.println("donner un entier");
        n=SC.nextInt();}
        while(n<0);
        return n;}
        
        public static boolean parite(int n){
            if(n%2==0){
                return true;
            }else{
                return false;
            }
        }


    
    public static void main(String[] args) {
        int x;
        for(int i =0; i < 10; i++){
            x=lecteur();
            if(parite(x)==true){
                System.out.println(x+"est paire");
            }
        }
    }
    
}
