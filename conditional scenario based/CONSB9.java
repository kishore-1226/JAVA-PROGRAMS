import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 10000;

        System.out.print("Enter withdrawal amount: ");
        int amount = sc.nextInt();

        if (amount > 0 && amount <= balance && amount % 100 == 0) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
        else {
            System.out.println("Invalid Withdrawal");
        }
    }
}
