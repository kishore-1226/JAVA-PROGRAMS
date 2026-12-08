import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int product = 0;

        for (int i = 1; i <= Math.abs(b); i++) {
            product = product + a;
        }

        if (b < 0) {
            product = -product;
        }

        System.out.println("Product = " + product);
    }
}