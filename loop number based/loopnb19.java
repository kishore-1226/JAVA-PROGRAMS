import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int sq=a*a;
      int temp=a'
      int divisor=1;
      while(temp>0){
        divisor*=10;
        temp/=10;
      }
      if(sq%divisor==a){
        System.out.println("Automorphic number");
      }
      else{
        System.out.println("not automorphic number")
      }
    }
}