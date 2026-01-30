import java.util.Scanner;

public class GcdLcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = sc.nextInt();

        int a = n;
        int b = x;

        while (n % x != 0) {
            int rem = n % x;
            n = x;
            x = rem;
        }
        int gcd = x;
        int lcm = (a * b) / gcd;

        System.out.println(gcd);
        System.out.println(lcm);

    }
}
