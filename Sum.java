import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        System.out.println("First No.. " + num1);
        int num2 = input.nextInt();
        System.out.println("Second No.. " + num2);
        int sum = num1 + num2;

        System.out.println("Sum = " + sum);

        //Calculate Temp C to F
         
        System.out.println("Please Enter Temp In Celcius: ");
        float temp = input.nextFloat();
        float tempf = (temp * 9/5) + 32;
        System.out.println(tempf);
    }
}