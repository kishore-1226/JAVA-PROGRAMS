import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pens = sc.nextInt();
        double price = sc.nextDouble();

        int free = (pens / 5) * 2;
        int payable = pens - free;

        double total = payable * price;

        System.out.println("Free Pens: " + free);
        System.out.println("Total Amount: " + total);
    }
}