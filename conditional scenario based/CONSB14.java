
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();

        if (age < 0) {
            System.out.println("Invalid Age");
        }
        else if (age < 12) {
            System.out.println("Child Ticket: Rs.100");
        }
        else if (age < 60) {
            System.out.println("Adult Ticket: Rs.200");
        }
        else {
            System.out.println("Senior Ticket: Rs.150");
        }
    }
}
