import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int mangoes = sc.nextInt();
        double price = sc.nextDouble();

        int free = mangoes / 3;
        int payable = mangoes - free;

        double total = payable * price;

        System.out.println("Free Mangoes: " + free);
        System.out.println("Total Amount: " + total);
    }
}