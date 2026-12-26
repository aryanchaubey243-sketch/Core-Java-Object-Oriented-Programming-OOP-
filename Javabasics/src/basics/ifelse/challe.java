package basics.ifelse;
import java.util.*;
public class challe {
  public static void main(String args[]){
Scanner s=new Scanner(System.in);
String num=s.nextLine();
if(num.matches("[01]+")) System.out.println(2);
else if(num.matches("[01234567]+")) System.out.println(8);

else if(num.matches("[0-9]+")) System.out.println(10);
else System.out.println(16);
s.close();
  }
 
}
