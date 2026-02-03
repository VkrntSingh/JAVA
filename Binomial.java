import java.util.Scanner;

public class Binomial {
    public static void display(int x , int xsquare, int n, int r, int npr){
         System.out.println(xsquare);
         System.out.println(n + "p" + r + " = " + npr);
    }
    public static int square(int x){
        int xsquare = x * x;
        return xsquare;
    }
    public static int fact(int x){
        int rv = 1;
        for (int i = 1; i <= x; i++){
            rv = rv * i;
        }
        return rv;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int x = sc.nextInt();
        int xsquare = square(x);
        
         int nfact = fact(n);
         int rfact = fact(n - r);
        
         int npr = nfact / rfact;
         display(x, xsquare, n, r, npr);
        display(x, xsquare, n, r, npr);
    }
}
