
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter purchase amount: ");
        double amount = sc.nextDouble();

        double discount;

        if (amount > 5000) {
            discount = 20;
        }
        else if (amount > 3000) {
            discount = 15;
        }
        else if (amount > 1000) {
            discount = 10;
        }
        else {
            discount = 0;
        }

        double finalAmount = amount - (amount * discount / 100);

        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Amount: " + finalAmount);
    }
}
