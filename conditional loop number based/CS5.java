import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
  
      int n=sc.nextInt();
      if(n>=100 && n<=999 || n<=-100 && n>=-999){
        System.out.println("its three digit");
      }
      else {
        System.out.println("its not");

      }

    }
}