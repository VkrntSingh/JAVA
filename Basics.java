import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {
       /*
         Syntax of if Statements:
         if (Boolean expression T or F) {
         //body
         } else {
            //do this
        }
       */
      int salary = 25000;
      if (salary > 150000) {
        salary = salary + 25000;
      }
      else if (salary < 26000){
        salary = salary + 5000;
      } else {
        salary = salary + 1000;
      }
      System.out.println(salary);

      Scanner in = new Scanner(System.in);
      int n = in.nextInt();

      for (int i = 0 ; i <= n ; i++) {
        System.out.println(i);
      }

      int num = 5;
      while (num <= 50) {
        System.out.println(num);
        num++;
      }

      int s = 1; 
      do {
            System.out.println(s);
            s++;
      } while(s != 1);
    }
}
