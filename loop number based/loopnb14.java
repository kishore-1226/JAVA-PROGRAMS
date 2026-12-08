import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      int og=a;
      int sum=0;
      while(a>0){
        int digit=a%10;
        int fact=1;
        for(int i=1;i<=digit;i++){
          fact=fact*i;               
        }
        sum=sum+fact;
        a=a/10;
      }
      if(sum==og){
        System.out.println("strong number");
      }
      else{
        System.out.println("not a strong number");
      }
 
}
}