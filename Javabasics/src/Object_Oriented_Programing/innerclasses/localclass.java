package Object_Oriented_Programing.innerclasses;
class localouter{
  void display(){
    class inner{
      void innerdisplay(){
        System.out.println("hii i am inner");
      }
    }
    inner i=new inner();
    i.innerdisplay();
  }
}

public class localclass {
  public static void main(String[] args) {
     localouter i=new localouter();
      i.display();
  }
  
}
