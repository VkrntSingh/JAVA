import java.util.Scanner;

public class Pytha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = a;
        if(b >= max){
            max = b;
        }

        if (c >= max){
            max = c;
        }

        if (max == a){
            boolean tria = ((b * b ) + (c * c)) == (a * a);
            System.out.println(tria);
        } else if(max == b){
               boolean tria = ((a * a ) + (c * c)) == (b * b);
               System.out.println(tria);
        } else {
            boolean tria = ((b * b ) + (a * a)) == (c * c);
            System.out.println(tria);
        }
    }
}
