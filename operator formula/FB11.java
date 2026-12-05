import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter radius");
      double r=sc.nextDouble();
      System.out.println("circumference is ");
      double p=2*Math.PI *r;
      System.out.println(p);

    }
}