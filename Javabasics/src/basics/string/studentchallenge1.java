package basics.string;
import java.util.*;
public class studentchallenge1 {
  public static void main(String args[]){
    Scanner s= new Scanner(System.in);
    System.out.print("Enter the email string ");
    String str;
    str=s.nextLine();
   if( str.contains("gamil"))
   {
    int ind=str.indexOf('@');
     String username=str.substring(0,ind);
   String domainname=str.substring(ind+1);
    System.out.println("yes "+str+" is a gamil string and username is "+username+" and domain name is "+domainname);
   }
   else System.out.println(str+" does not contain gamil please enter valid ");
      s.close();
  }
}
