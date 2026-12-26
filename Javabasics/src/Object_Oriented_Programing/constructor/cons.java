package Object_Oriented_Programing.constructor;
import java.util.*;
class Cylinder{
  private float radius;
  private float height;
  public Cylinder(){
    radius =1;
    height=1;
  }
  public Cylinder(float a,float b){
    setradius(a);
    setheight(b);
    // radius=a;
    // height=b;

  }
  public void setradius(float a){
    radius=a;
  }
  public void setheight(float b){
    height=b;
  }
  public double getradius(){
   return radius;
  }
  public double getheight(){
  return height;
  }
  public double volume(){
    return Math.PI*radius*radius*height;
  }
  public double area(){
    return 2 * Math.PI * radius * (radius + height);
  }
  public double lidarea(){
    return Math.PI*radius*radius;
  }
}

public class cons {
  public static void main(String args[]){
    Cylinder c1=new Cylinder();
    System.out.println("the default value of the radius and the height "+c1.getradius()+" "+c1.getheight());
    float a=0.0f; float b=0.0f;
    Scanner s=new Scanner(System.in);
     System.out.println("see no change on c1 "+c1.area());
     System.out.println("Enter the first number ");    
    if(s.hasNextFloat()){
      a=s.nextFloat();
      System.out.println("Enter the second number ");
      if(s.hasNextFloat()){
         b=s.nextFloat();
      }
      else{
      System.out.println("enter a float value");
    }

    }
    else{
      System.out.println("enter a float value");
    }
    System.out.println(a+" "+b);
   Cylinder c2=new Cylinder(a,b);
       System.out.println("the arugment value of the radius and the height "+c2.getradius()+" "+c2.getheight());
           System.out.println("thevalue of the volume and the area and lidarea "+c2.volume()+" "+c2.area()+" "+c2.lidarea());
           System.out.println("see no change on c1 "+c1.area());  

  s.close();
  }
  
}
