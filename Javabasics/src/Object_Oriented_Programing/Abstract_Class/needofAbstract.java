package Object_Oriented_Programing.Abstract_Class;
abstract class hospital{
  abstract void emergency();
  abstract void appointment();
  abstract void admit();
  abstract void billing();
}
class myhospital extends hospital{
  myhospital(){
    System.out.println("const");
  }
  public void emergency(){
      System.out.println("emergency ward avalible");
  }
     void appointment(){
      System.out.println("appointment avalible");
     }
  void admit(){
    System.out.println("admit avalible");
  }
 void billing(){
System.out.println("amount billed");
 }

}

public class needofAbstract {
  public static void main(String[] args) {
      hospital r1=new myhospital();
      r1.admit();
  }
}
