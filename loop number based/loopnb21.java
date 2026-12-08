import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        while (n > 1 && n % 3 == 0) {
            n = n / 3;
        }

        if (n == 1) {
            System.out.println("Power of 3");
        } else {
            System.out.println("Not a Power of 3");
        }
    }
}