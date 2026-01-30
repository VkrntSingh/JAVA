import java.util.Scanner;

public class RevNo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        int ans = 0;

        while(num > 0){
            int rem = num % 10;
            num /= 10;
            System.out.println(rem);

            ans = ans * 10 + rem;
        }
        System.out.println("Reversed no is ..." + ans);
    }
}
