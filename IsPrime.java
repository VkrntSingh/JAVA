import java.util.Scanner;

public class IsPrime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for(int i = 0; i < t; i++){
            int n =  sc.nextInt();

             int count = 0;
        for(int div = 2; div <= Math.sqrt(n) ; div++){
            if( n % div == 0){
                count++;
                break;
            }
        }

        if (count == 0){
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }
       
        }

        int low = sc.nextInt();
        int high = sc.nextInt();
         for (int a = low; a <= high; a++ ){
            int e = 0;
            for (int d = 2; d <= Math.sqrt(a); d++){
                if (a % d == 0){
                    e++;
                    break;
                }
            }
            if (e == 0){
                System.out.println(a);
            }
         }
         
    }
}
