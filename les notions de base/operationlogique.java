import java.util.Scanner;
public class operationlogique {
    public static void main(String[] args) {
        int A=6, B=21;
        boolean RES;
        RES=A>B;
        System.out.println("A>B? "+RES);
        RES=!(A>B);
        System.out.println("!(A>B)? "+RES);
        RES=A<B;
        System.out.println("A<B? "+RES);
        RES=A==B;
        System.out.println("A==B? "+RES);
        RES=A!=B;
        System.out.println("A!=B? "+RES);
        RES=(A<B)&(A==B);
        System.out.println("(A<B)&(A==B)? "+RES);
        RES=(A<B)&(A==B);
        System.out.println("(A<B)|(A==B)? "+RES);
        RES=(A<B)^(A==B);
        System.out.println("(A<B)^(A==B)? "+RES);
        RES=A<B?true:false;
        System.out.println("A<B?true:false "+RES);

        






        
    }
}
