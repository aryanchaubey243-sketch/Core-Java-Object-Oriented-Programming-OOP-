package basics.startofjava;
import java.util.*;
public class arithmatic {
  public static void main(String args[]){
 Scanner s=new Scanner(System.in);
  int a,b=0,c;
  byte d;
  System.out.println("enter two numbers");
  a=s.nextInt();
  if(s.hasNextInt()){
    b=s.nextInt();
  }
  else System.out.println("Entera integer");
  System.out.println("Now enter d");
  d=s.nextByte();
  c=(a+b)/(2*d);
  System.out.println("your numers are "+a+" "+b+" "+d+" and the c is "+c);
  s.close();

System.out.println(10/2+20/2);
}
  
}
