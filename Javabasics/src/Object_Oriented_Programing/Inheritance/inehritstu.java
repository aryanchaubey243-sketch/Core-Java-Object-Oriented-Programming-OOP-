package Object_Oriented_Programing.Inheritance;

class circle{
  public double radius;
  public circle(){
    radius=0.0;
  }
  public double area(){
    return Math.PI*radius*radius;
  }
   public double peri(){
    return Math.PI*radius*2;
  }
  public double cicumference(){
    return peri();
  }
}
class cylinder extends circle{
  public double height;
  public double volume(){
    return area()*height;  //able to call area without creating an object since it is inherited inside cylinder 
  }
} 
public class inehritstu {
  public static void main(String[] args) {
    cylinder c=new cylinder();
    c.radius=7.0;
    c.height=10.0;
    System.out.println("volume "+c.volume());
       System.out.println("area "+c.area());
  }
  
}
