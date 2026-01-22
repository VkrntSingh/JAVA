import java.util.Scanner;

public class Question1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
          
        int a = input.nextInt();
        System.out.println("Enter a Integer : " + a);
        int b = input.nextInt();
          System.out.println("Enter a Integer : " + b);
        int c = input.nextInt();
          System.out.println("Enter a Integer : " + c);

       int max = a;
       if (b > max) {
        max = b;
       } else if (c > max){
        max = c;
       } else {
        max = a;
       }
       System.out.println("By Comparing these three values the greater one is : " + max);

       int d = input.nextInt();
         System.out.println("Enter a Integer : " + d);
       int e = input.nextInt();
         System.out.println("Enter a Integer : " + e);
       int f = input.nextInt();
         System.out.println("Enter a Integer : " + f);

       int max1 = Math.max(max, Math.max(f, Math.max(d , e)));

       System.out.println("By comparing all these values the greater one is : " + max1);
    }
}
