// import java.util.Scanner;

public class TypeCasting {
    public static void main(String[] args) {
        //Scanner x = new Scanner(System.in);
        
        //type casting
        //int num = (int)(69.99f);
        // System.out.println(num);
    
        //automatic type promotion in expression
        // int a = 107;
        // byte b = (byte)(a);   //107 % 106 = 1
        // System.out.println(b);

        // byte c = 20;
        // byte d = 30;
        // byte e = 100;
        // int f = (c * d) / e;
        
        
        // System.out.println(f);


        // int number = 'a';
        //  System.out.println(number);
        // System.out.println("नमस्ते");

        //  System.out.println(5 * 2.2);

        byte b = 42;
        char c = 'a';
        short s = 1024;
        int i = 50000;
        float f = 5.69f;
        double d = 0.24456;
        double result = (f * b) + (i / c) - (d - s);
        //float + int - double = double
        System.out.println((f * b) +" " +(i / c) +" "+ (d - s));
        System.out.println(result);

    }
}