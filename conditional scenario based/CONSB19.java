
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter data used in GB: ");
        double data = sc.nextDouble();

        double totalData = 10;

        if (data < 0) {
            System.out.println("Invalid Data Usage");
        }
        else if (data >= totalData) {
            System.out.println("Data Over");
        }
        else if (data >= 5) {
            System.out.println("Half Consumed");
        }
        else {
            System.out.println("Low Data");
        }
    }
}
