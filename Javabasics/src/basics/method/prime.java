package basics.method;
import java.util.*;
public class prime {
 static Boolean primecheck(int n){
    for(int i=2;i<n;i++){
      if(n%i==0){
        return false;
      }
    }
  return true;
  }
  public static void main(String args[]){
    int n;
    Scanner s=new Scanner(System.in);
    System.out.println("Enter the number ");
    n=s.nextInt();
    if(primecheck(n)) System.out.println("Prime");
    else System.out.println("Not prime");
     s.close();
  }
}
