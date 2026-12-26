package Object_Oriented_Programing.ExceptionHandeling.throwandthrows;
import java.util.*;
import java.io.*;
public class resoucedemo {
  static FileInputStream fi;
  static Scanner sc;
  static void divide() throws Exception{
  //fi=new FileInputStream("C:/Users/Aryan/OneDrive/Desktop/Myjava/Text.txt");
  try (FileInputStream  fi=new FileInputStream("C:/Users/Aryan/OneDrive/Desktop/Myjava/Text.txt");){ //try with resource 
    sc=new Scanner(fi);
  int a=sc.nextInt();
   // int b=sc.nextInt();
  int c=sc.nextInt();
  // System.out.println(a/b);
    System.out.println(a/c);
  }
  //   finally{
  //   fi.close(); //resources are ot closed without finally or new resource
  //   sc.close();}
 }

  public static void main(String[] args) throws Exception{
    try{  divide();}
    catch(Exception e){
      System.out.println(e);
    }
// int x=sc.nextInt();
// System.out.println(x);
  }
}
