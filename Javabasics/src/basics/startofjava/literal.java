package basics.startofjava;
import java.util.*;
public class literal {
  public static void main(String args[]){
    Scanner s= new Scanner(System.in);
    int a,b,c;
    System.out.println("enter a");
    a=s.nextInt();
    System.out.println("enter b");
    b=s.nextInt();
    c=5*a+7*b;
    //System.out.print("the result is now printed in same line ln is endl here");
   System.out.println("the result is "+c);


    s.close();
  }
}
