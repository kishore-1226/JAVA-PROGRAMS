import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  int a = sc.nextInt();
    
    if(a>= 35){
      System.out.println(a + " pass");
    }
    else{
      System.out.println(a + " fail ");
    }
  }

}