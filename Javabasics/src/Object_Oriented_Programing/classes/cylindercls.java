package Object_Oriented_Programing.classes;
class cylinder{
  public int radius;
  public int height;
  
  public double volume(){
    return Math.PI*radius*radius*height;
  }
   public double surfacearea(){
    return 2*lidarea()+2*Math.PI*radius*height;
  }
  public double lidarea(){
  
      return Math.PI * radius * radius;
   
  }
}
public class cylindercls {
  public static void main(String args[])
{  cylinder c1=new cylinder();   //object creation c1 refrence
        
            c1.radius=7;
            c1.height=10;
         
          System.out.println(c1.volume());
          System.out.println(c1.surfacearea());
          System.out.println(c1.lidarea());
}
  
}
