import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
    //    System.out.println("please enter some input: ");
    //   int rollno = input.nextInt();
    //   System.out.println("Your Roll Number is " + rollno);

    String name = input.nextLine();
    System.out.println("My name is " + name);

    float marks = input.nextFloat();
    System.out.println(marks);
    }
}