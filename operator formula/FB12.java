import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter side");
      double s=sc.nextDouble();
      System.out.println("surface area is ");
      double su=6*s*s;
      System.out.println(su);
      System.out.println("volume is ");
      double v=s*s*s;
      System.out.println(v);
      System.out.println("perimeter is ");
      double p=12*s;
      System.out.println(p);

    }
}