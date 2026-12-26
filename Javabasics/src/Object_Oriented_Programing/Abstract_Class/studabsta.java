package Object_Oriented_Programing.Abstract_Class;
abstract class shape{//no attributes for it and no formula sice since shape can be anything 
  abstract public void area();
  abstract public void perim();
}
class circle extends shape{
 public float radius;
//  public circle(float radius){
//   this.radius=radius;
//  }
  public void area(){
 System.out.println("area circle has "+3.14*radius*radius);
  }
   public void perim(){
    System.out.println("perim circle has "+3.14*radius*2);
    
  }
}
class rect extends shape{
  public float length,breadth;
//   public rect(float length,float breadth){
//   this.length=length;
//   this.breadth=breadth;
//  }
  public void area(){
     System.out.println("area rect has "+length*breadth);
 
  }
   public void perim(){
    System.out.println("perim rect has "+2*(length+breadth));
  }
}

public class studabsta {
  public static void main(String[] args) {
    circle c1=new circle();
    rect c2=new rect();
    c1.radius=5f;
    c2.length=5f;
    c2.breadth=5f;
    c1.area();
    c2.area();
    c1.perim();
    c2.perim();
   

      
  }
}
