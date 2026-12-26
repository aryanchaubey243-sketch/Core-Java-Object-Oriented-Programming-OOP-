package Object_Oriented_Programing.ExceptionHandeling.throwandthrows;

 
// public class showfinally {
//   // static int meth1(){
//   //   int x=10;
//   // try{
import java.io.FileReader;
     
//   //   return x;
 
//   // }
//   // finally{
//   //    System.out.println("heee");
//   //    return x=20;
//   // }
//   //}  public static void main(String[] args) {
//       //System.out.println(meth1());
//   //}
// }
public class checkedunchecked {
  static void meth1() throws Exception {
    FileReader f1=null;
    try{
   f1=new FileReader("demo2.java"); // without try it will not let you execute the program
      
    }
   finally{
     f1.close();
   }
   
 }
  
   static void meth2()throws Exception{
    meth3();
  }
   static void meth3()throws Exception{
    meth1();
  }
  public static void main(String[] args) throws Exception {
     meth2(); 
  }
}
