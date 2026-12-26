package Object_Oriented_Programing.ExceptionHandeling.throwandthrows;
class negativeDimensionException extends Exception{

  @Override
  public String toString(){
    return "Dimension can not be negtive ";

  }
}
public class userdefind {
     static int area(int l,int b) throws negativeDimensionException{
  if(l<0||b<0){
    throw new  negativeDimensionException ();
  }
  return l*b;

}
// here if negativeDimensionException insted of this Exception is used then you must handle that Exception in catch by Eception e cause it can show any type of error

static void meth1() throws negativeDimensionException{
  
    int a=area(10,-2);
    System.out.println(a);

}
  public static void main(String[] args) {
    try{
       meth1();
    }
    catch( negativeDimensionException e){
      e.printStackTrace();
    System.out.println(e.toString());
    }
  }
}
