package basics.startofjava;
import java.util.*;
public class readingfromkeybod {
  public static void main(String arg[]){
  Scanner s=new Scanner(System.in);
  int x;
  //s.useRadix(2); reads binary
 if (s.hasNextInt()) {
     x= s.nextInt();
    System.out.println(x);
} else {
    System.out.println("Not an integer");
}
 
  s.close();
  }
}
