import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int pdt=1;
      if(n==0){
        pdt= 0;
      }
      else{
      while(n!=0){
        int a=n%10;
        pdt=pdt*n;
        n/=10;
      }}
      System.out.println(pdt);
  
    }
}