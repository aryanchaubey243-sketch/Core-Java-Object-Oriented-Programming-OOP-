package Object_Oriented_Programing.ExceptionHandeling.Exceptionclass;



class lowbalanceException extends Exception{
  @Override
public String getMessage(){
  return "Balance should be maintained 5000 ";
}
}
public class Userdefinedexp {
   static void meth1(){
    try{
  throw new lowbalanceException();
    }
    catch(lowbalanceException e){
      System.err.println(e.toString());
      System.err.println(e.getMessage());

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
