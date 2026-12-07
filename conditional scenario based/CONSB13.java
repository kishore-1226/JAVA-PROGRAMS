
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter battery percentage: ");
        int battery = sc.nextInt();

        if (battery < 0 || battery > 100) {
            System.out.println("Invalid Battery Percentage");
        }
        else if (battery > 75) {
            System.out.println("Full");
        }
        else if (battery >= 30) {
            System.out.println("Moderate");
        }
        else {
            System.out.println("Low");
        }
    }
}
