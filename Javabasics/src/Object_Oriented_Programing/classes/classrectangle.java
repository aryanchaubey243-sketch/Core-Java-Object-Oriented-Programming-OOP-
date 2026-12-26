package Object_Oriented_Programing.classes;
class rectangle{
  public int length;
  public int breadth;
  public int area(){
    return length*breadth;
  }
   public int perimeter(){
    return 2*(length+breadth);
  }
  public Boolean issquare(){
    if(length==breadth) return true;
    else return false;
  }
}
public class classrectangle {
  public static void main(String args[]){
  rectangle r1=new rectangle();
  r1.length=9;
  r1.breadth=7;
  System.out.println(r1.area());
    System.out.println(r1.perimeter());
  System.out.println(r1.issquare());
  }
}
