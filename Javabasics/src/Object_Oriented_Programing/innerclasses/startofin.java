package Object_Oriented_Programing.innerclasses;
class outer{
  private int x=5;

  class innner {
    int y=10;
    void displayinner(){
      System.out.println("outer "+x+" inner"+y);
    }
  }
  void displayouter(){
      System.out.println("outer "+x);
      innner i=new innner();
       System.out.println(i.y);
      i.displayinner();
    }
        innner i=new innner();
}
public class startofin {
  public static void main(String[] args) {
      outer o=new outer();
      System.out.println(o.i.y);
      System.out.println();
      o.i.displayinner();
      //outer .innner j=new outer().new innner();// same as o.i but here we have created object in main 
    
  }
}
