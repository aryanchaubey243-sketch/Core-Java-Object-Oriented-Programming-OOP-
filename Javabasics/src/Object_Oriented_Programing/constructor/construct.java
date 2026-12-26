package Object_Oriented_Programing.constructor;
class rectangle{
  private float length;
  private float breadth;
  public rectangle(){  // replaxcement of default constructoer
    length=1f;
    breadth=1f;
  }
  public rectangle(float a,float b){  //  constructoer prameterised
    length=a;
    breadth=b;
  }
  public double area(){
    return length*breadth;

  }
  public float getlength(){
    return length;
  }
  public float getbreadth(){
    return breadth;
  }
}
public class construct {
  public static void main(String abc[]){
    rectangle r=new rectangle();
    System.out.println("values of default constructor "+r.getlength()+" "+r.getbreadth());
    System.out.println("value of area with default len breath "+r.area());
    rectangle r1=new rectangle(10f,20f);
        System.out.println("values of parameter constructor "+r1.getlength()+" "+r1.getbreadth());
    System.out.println("value of area with parameter len breath "+r1.area());
  }
  
}
