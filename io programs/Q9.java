import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hex = sc.next();
        int num = Integer.parseInt(hex,16);
        System.out.print(num);
    }
}