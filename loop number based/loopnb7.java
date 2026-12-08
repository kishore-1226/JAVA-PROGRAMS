import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int og=n;
      int temp=n;
      int count=0;
      int sum=0;
      while(temp>0){
        count++;
        temp/=10;
      }
      temp=n;
      while(temp>0){
        int digit=temp%10;
        int power=1;
        for(int i=1;i<=count;i++){
          power=power*digit;           
        }
        sum=sum+power;
        temp=temp/10;
      }
      if(og==sum){
        System.out.println("armstrong");
      }
      else{
        System.out.println("not armstrong");
      }
  
    }
}