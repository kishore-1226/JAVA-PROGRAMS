import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter length");
      double l=sc.nextDouble();
      System.out.println("enter breadth");
      double b=sc.nextDouble();
      System.out.println("enter height");
      double h=sc.nextDouble();
      System.out.println("surface area is ");
      double su=2*(l*b+b*h+h*l);
      System.out.println(su);
      System.out.println("volume is ");
      double v=l*b*h;
      System.out.println(v);

    }
}