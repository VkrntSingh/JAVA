import java.util.Scanner;

public class DecToBase {
    public static int dectobase(int n , int r){
        int rv = 0;

        int p = 1;
        while( n != 0){
           int dig = n % r;
           n = n / r;
           
           rv += dig * p;
           p = p * 10;

        }
        return rv;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        int chng = dectobase(n, r);
        
        System.out.println(chng);


    }
}
