import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter x1");
      double x1=sc.nextDouble();
      System.out.println("enter y1");
      double y1=sc.nextDouble();
      System.out.println("enter x2");
      double x2=sc.nextDouble();
      System.out.println("enter y2");
      double y2=sc.nextDouble();
      double a= x2-x1;
      double b= y2-y1;
      double c= Math.pow(a,2) + Math.pow(b,2);
      double d= Math.sqrt(c);
      System.out.println(d);

    }
}