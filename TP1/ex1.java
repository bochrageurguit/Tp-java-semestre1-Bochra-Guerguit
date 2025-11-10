import java.util.Scanner; 
public class ex1 {
    public static void main(String[] args) {
        int a=8,b=17;
        boolean res;
        res=a>b;
        System.out.println("a>b?:"+res);
        res=!(a>b);
        System.out.println("!(a>b)+"+res);
        res=a==b;
        System.out.println("a==b"+res);
        res=a!=b;
        System.out.println("a!=b:"+res);
        res=(a<b)&(a==b);
        System.out.println("(a<b&(a==b))?:"+res);
        res=(a<b)(a==b);
        System.out.println("(a<b&(a==b))?:"+res);

    }
}
