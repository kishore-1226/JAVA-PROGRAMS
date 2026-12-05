import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int roll = sc.nextInt();
        String name = sc.next();

        System.out.printf("Roll No: %d, Name: %s", roll, name);
    }
}