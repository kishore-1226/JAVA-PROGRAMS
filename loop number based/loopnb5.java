import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int rev=0;
      if(n==0){
        rev= 0;
      }
      else{
      while(n>0){
        int a=n%10;
        rev=rev*10+a;
        n/=10;
      }}
      System.out.println(rev);
  
    }
}