
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter mobile number: ");
        String number = sc.next();

        if (number.length() == 10 && number.matches("[0-9]+")) {
            System.out.println("Valid Number");
        }
        else {
            System.out.println("Invalid Number");
        }
    }
}
