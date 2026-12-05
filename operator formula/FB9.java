import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter length");
      double l=sc.nextDouble();
      System.out.println("enter breadth");
      double b=sc.nextDouble();
      System.out.println("perimeter is ");
      double p=2*(l*b);
      System.out.println(p);

    }
}