package basics.string;

import java.util.Scanner;

public class studentchallenge2 {
  public static void main(String args[]){
        Scanner s= new Scanner(System.in);
    System.out.print("Enter the binary/hexadecimal string ");
    String str;
    str=s.nextLine();
    if(str.matches("[01]+")){
      System.out.println("yes "+str+" is a binary string");
    }
    else if(str.matches("(?i)[0-9A-F]+")){
      System.out.println("yes "+str+" is a hexadecimal string");
    }
    else System.out.println("the above string was not a valid binary/hexadecimal string ");
     System.out.println("Please enter a date in format ie* dd/mm/yy");//arun birthday gf 03/04/2005
    String date=s.nextLine();
    if(date.matches("(0[1-9]|[12][0-9]|3[01])[-,/](0[1-9]|1[0-2])[-,/](18\\d{2}|19\\d{2}|20(0\\d|1\\d|2[0-6]))")
){
      System.out.println(date+" is a valid date in format of dd/mm/yyyy");
    }
    else System.out.println("Please enter in correct format ie* dd/mm/yyyy");
    s.close();
  }
}
