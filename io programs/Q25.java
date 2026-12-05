import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String house = sc.nextLine();
        String street = sc.nextLine();
        String city = sc.nextLine();
        String pincode = sc.nextLine();

        System.out.println(house + "\n" + street + "\n" + city + "\n" + pincode);
    }
}