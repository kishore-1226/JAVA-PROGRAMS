import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter price");
      double price=sc.nextDouble();
      System.out.println("enter discount percentage");
      double discount=sc.nextDouble();

      double discountamt=price*discount/100;
      double finalprice=price-discountamt;
      System.out.println(finalprice);

    }
}