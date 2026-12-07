
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle speed: ");
        int speed = sc.nextInt();

        if (speed > 100) {
            System.out.println("Speed Exceeded 100 km/h");
        }
        else {
            System.out.println("Speed Within Limit");
        }
    }
}
