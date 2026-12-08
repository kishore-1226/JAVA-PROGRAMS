import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (N): ");
        int n = sc.nextInt();

        System.out.print("Enter exponent (M): ");
        int m = sc.nextInt();

        int power = 1;

        for (int i = 1; i <= m; i++) {
            power = power * n;
        }

        System.out.println("Result = " + power);
    }
}