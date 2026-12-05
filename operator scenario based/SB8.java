import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int trays = sc.nextInt();
        int cakes = sc.nextInt();

        int total = trays * cakes;

        System.out.println("Total cakes: " + total);
    }
}