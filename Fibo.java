import java.util.Scanner;

public class Fibo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a fibonacci number:");
        int n = input.nextInt();
        System.out.println();
       int x = 0;
       int y = 1;
       System.out.println("Fibonacci Series up to  " + n + "  :");
       int i = 1;
       while( i <= n){
        System.out.println(x + " ");
        int temp = x + y;
        x = y;
        y = temp;
        i++;
        

       }
       
        
    //counts number
       int a = input.nextInt();

       int b = 0;

       while(n > 0) {
        int rem = a % 10;
        if (rem == 5 ){
            b++;
        }
        a = a / 10;
       }

       System.out.println("The count is :" + b);
    }
}
