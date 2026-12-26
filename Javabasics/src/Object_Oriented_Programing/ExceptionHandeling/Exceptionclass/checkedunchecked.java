package Object_Oriented_Programing.ExceptionHandeling.Exceptionclass;

import java.io.FileInputStream;

/* UnCHECKED EXCEPTION 


public class checkedunchecked {
  static void meth1(){
 try{
  System.out.println(5/0);
// no error raised by compiler but/0 is illegal 
 } 
 catch(Exception e){
  //System.out.println(e);//println(e.toString());// it take tostring for printing
  System.out.println(e.getMessage());
  e.printStackTrace();
 }
  }
   static void meth2(){
    meth3();
  }
   static void meth3(){
    meth1();
  }
  public static void main(String[] args) {
     meth2(); 
  }
}

*/


///* checked exception 

public class checkedunchecked {
  static void meth1(){
    try{
  FileInputStream f1=new FileInputStream("demo2.java"); // without try it will not let you execute the program
       f1.close();
    }
    catch(Exception e){
   System.out.println(e);
    }
   
 }
  
   static void meth2(){
    meth3();
  }
   static void meth3(){
    meth1();
  }
  public static void main(String[] args) {
     meth2(); 
  }
}
 // */
