package Object_Oriented_Programing.innerclasses;
abstract class my{
  abstract void display();
}
class annonymousinner{
public void meth1(){
 
  my m=new my(){
    public void display(){
      System.out.println("hii i am annonymous");
    }
  };
   m.display();
}
}

public class annoynomsinner {
  public static void main(String[] args) {
      annonymousinner i=new annonymousinner();
      i.meth1();
  }
  
}
