import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter candy");
      int c=sc.nextInt();
      System.out.println("enter people");
      int p=sc.nextInt();


      double eq=c/p;
      System.out.println(eq);

    }
}