package Object_Oriented_Programing.Abstract_Class;
 abstract class Super{
 public Super(){
  System.out.println("super const");
}
public void meth1(){
   System.out.println("super meth1");
}
abstract public void meth2();
}
class sub extends Super{
 @Override
  public void meth2(){
  System.out.println("meth2 o");
  }
}

public class introAb {
  public static void main(String[] args) {
      Super r1=new sub();
      r1.meth2(); 
  }
  
}
