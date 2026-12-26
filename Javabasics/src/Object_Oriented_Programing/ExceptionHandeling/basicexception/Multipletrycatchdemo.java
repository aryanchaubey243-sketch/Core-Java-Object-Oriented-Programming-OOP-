package Object_Oriented_Programing.ExceptionHandeling.basicexception;
import java.util.Scanner;
public class Multipletrycatchdemo {
  public static void main(String[] args) {
      Scanner sc=new Scanner(System .in);
      int []arr={2,5,0,3,5};
      int b,c,ind;
      System.out.println("ENter the number who will divide "); 
      b=sc.nextInt();
         System.out.println("ENter the index which will be divided "); 
      ind=sc.nextInt();
      try{
        int val=arr[ind];
        try{
      c=val/b;
      System.out.println("Divison "+c);
        }
        catch(ArithmeticException e){
          System.out.println("invalid attempt "+e);
        }
    }
    catch(ArrayIndexOutOfBoundsException e){
      System.out.println("HII please inter a valid index ");
    }
      System.out.println("Thank you");
      sc.close();
  }
}
