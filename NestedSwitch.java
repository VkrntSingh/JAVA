import java.util.Scanner;

public class NestedSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int empID = input.nextInt();
        String dept = input.next();

    switch (empID) {
       case 1 -> System.out.println("Vikrant");
       case 2 -> System.out.println("Saurav");
       case 3 -> {
        System.out.println("Emp Number 3");
        switch (dept) {
           case "IT" -> System.out.println("IT DEPARTMENT");
           case "Management" -> System.out.println("Management Department");
           default -> System.out.println("No Department Entered");
        }
        
       }
       default -> System.out.println("No Employee ID Entered");
    }
    }
}
