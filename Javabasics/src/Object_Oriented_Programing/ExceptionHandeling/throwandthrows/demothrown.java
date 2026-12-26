package Object_Oriented_Programing.ExceptionHandeling.throwandthrows;

 
public class demothrown {
   static int area(int l,int b) throws Exception{
  if(l<0||b<0){
    throw new Exception("Negative values not allowes in Dim");
  }
  return l*b;

}
static void meth1() throws Exception{
  
    int a=area(10,-2);
    System.out.println(a);

}
  public static void main(String[] args) {
    try{
       meth1();
    }
    catch(Exception e){
    System.out.println(e);
    }
  }
  
}
