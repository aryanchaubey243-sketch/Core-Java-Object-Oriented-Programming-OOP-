package basics.string;
// import java.util.*;
public class studentchallenge3 {
  public static void main(String args[]){
  //  Scanner s=new Scanner(System.in);
   String str=" ";
  // str=s.nextLine();
   str=str.replaceAll("(?i)[^a-z0-9]","");
   System.out.println(str+" "+str.length());
   //s.close();
  }
}
