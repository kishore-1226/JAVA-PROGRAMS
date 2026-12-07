import java.util.Scanner;
public class Main{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    double temp=sc.nextDouble();
    if(temp<100){
      System.out.println("no fever");
    }
    else{
      System.out.println("fever");
    }

  }
}