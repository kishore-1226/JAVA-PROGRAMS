import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      boolean found=false;
      for(int i=0;i<=a;i++){
        if(i*i==a){
          found=true;
          break;
        }
      }
      if(found){
        System.out.println("perfect square");
      }
      else{
        System.out.println("not a perfect square");
      }
 
}
}