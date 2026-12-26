package Object_Oriented_Programing.innerclasses;
class staouter{
  static int x=5;int y=4;
  static class inner{
    void display(){
      System.out.println(x);
     //  System.out.println(y);y can not be accesed since this class static can only static things of outer class
    }
  }
}

public class staticinner {
  public static void main(String[] args) {
      staouter.inner i=new staouter.inner();
      i.display();
     // System.out.print();
  }
}
