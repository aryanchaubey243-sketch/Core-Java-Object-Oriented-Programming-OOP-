package Object_Oriented_Programing.interfaces;
 interface test{
   int X=5;
  void meth1();
  void meth2();

 public static void meth3(){
  System.out.println(X);

 }
 }
 class test2 implements test{
 int X=7;
  public void meth1(){
    System.out.println("hii 1");
  }
  public void meth2(){
    System.out.println("hii 2");
  }
  void print (){
System.out.println(X);
  }
     
  public void meth3(){
    System.out.println("hii 2");
  }
 }
 
public class practisinginterface {
  public static void main(String[] args) {
      test2 obj1=new test2();
      obj1.meth1();
      obj1.meth2();
      obj1.meth3();
      obj1.print();
      System.out.println(obj1.X);
      test.meth3();
  }
}
