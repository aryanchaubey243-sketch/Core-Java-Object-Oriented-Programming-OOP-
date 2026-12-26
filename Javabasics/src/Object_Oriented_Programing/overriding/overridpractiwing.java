package Object_Oriented_Programing.overriding;
class Super{
  public void display(){
    System.out.println("Super class display");
  }
  
}
class sub extends Super{
  @Override    //annotation
  public void display(){
    System.out.println("Sub class display");
  }
}

public class overridpractiwing {
  public static void main(String[] args) {
      Super s=new Super();
      s.display();
       Super s1=new sub();
       s1.display();
  }
}
