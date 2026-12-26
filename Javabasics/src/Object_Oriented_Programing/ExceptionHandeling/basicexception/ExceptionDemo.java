package Object_Oriented_Programing.ExceptionHandeling.basicexception;
import java.util.Scanner;
public class ExceptionDemo {
  public static void main(String[] args) {
      int a,b,c;
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the  numbers ");
      a=sc.nextInt();
      b=sc.nextInt();
      try{
      c=a/b;
      System.out.println("div is succ "+c);
      }
      catch(ArithmeticException e){
        System.out.println("give a proper denominator it should not be 0 ");

      }
       System.out.println("BYE");
sc.close();
  }
  
}
