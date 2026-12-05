import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String oct = sc.next();
        int num = Integer.parseInt(oct,8);
        System.out.print(num);
    }
}