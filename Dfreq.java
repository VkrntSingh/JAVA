import java.util.Scanner;

public class Dfreq {
    public static int getDigit(int n, int r){
        int rv = 0;
        while(n != 0){
           int dig = n % 10;
           n = n / 10;

           if(dig == r){
            rv++;
           }
        }
         return rv;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        int f = getDigit(n, r);
        System.out.println(f);

    }
}
