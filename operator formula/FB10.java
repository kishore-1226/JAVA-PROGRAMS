import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter a");
      double a=sc.nextDouble();
      System.out.println("enter b");
      double b=sc.nextDouble();
      System.out.println("enter c");
      double c=sc.nextDouble();
      System.out.println("perimeter is ");
      double p=a+b+c;
      System.out.println(p);

    }
}