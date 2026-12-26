package Object_Oriented_Programing.classes;
class circle
{
  public double radius;   //behaviour or properties
  public double area(){
    return Math.PI*radius*radius;
  }
  public double perimeter(){    //method
    return 2*Math.PI*radius;
  }
}
public class cls {
  
  public static void main(String ...arg){
          circle c1=new circle();   //object creation c1 refrence
        
            c1.radius=7;
         
          System.out.println(c1.area());
          System.out.println(c1.perimeter());
         
              
  }
  
}

