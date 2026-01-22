import java.util.Scanner;

public class Fibo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a fibonacci number:");
        int n = input.nextInt();

        int p = 0;
        int i = 1;
        int count = 2;
        
        while(count <=n) {
            int temp = i;
            i = i + p;
            p = temp;

            count++;
        }
        System.out.println("Here Is your fibo no.." + i);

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
