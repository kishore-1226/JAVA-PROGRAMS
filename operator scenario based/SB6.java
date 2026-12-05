import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bytes = sc.nextInt();

        int bits = bytes * 8;

        System.out.println("Bits: " + bits);
    }
}