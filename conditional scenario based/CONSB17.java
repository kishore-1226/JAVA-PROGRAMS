
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        if (day >= 1 && day <= 5) {
            System.out.println("Weekday Ticket: Rs.150");
        }
        else if (day == 6 || day == 7) {
            System.out.println("Weekend Ticket: Rs.200");
        }
        else {
            System.out.println("Invalid Day");
        }
    }
}
