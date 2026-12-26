package basics.startofjava;
import java.util.*;
public class Quadratic {
  public static void main(String args[]){
    Scanner s=new Scanner(System.in);
    int a,b,c;
    System.out.println("enter coeffict a");
   a=s.nextInt();
    System.out.println("enter coeffict b");
   b=s.nextInt();
    System.out.println("enter coeffict c");
       c=s.nextInt();
       double k=Math.sqrt(b*b-4*a*c);
       float r1=(float)(-b+k)/(2*a);
       float r2=(float)(-b-k)/(2*a);
       System.out.println("the roots are "+ r1+ " "+r2);
      s.close();
  }
  
}
