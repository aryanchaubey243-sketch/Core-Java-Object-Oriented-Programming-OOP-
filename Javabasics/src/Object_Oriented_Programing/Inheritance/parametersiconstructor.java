package Object_Oriented_Programing.Inheritance;
class rectangle {
  int length;
  int breadth;
  int x=10;
  rectangle (int length,int breadth,int x){
    this.length=length;
    this.breadth=breadth;
    this.x=x;
  }

}
class cuboid extends rectangle{
  int height;
  int x=20;
  cuboid(int l,int b,int h,int y){
    super(l,b,y);
    height=h;
  }
  void display(){
   // super.x=800;
    System.out.println((super.x));
        System.out.println((x));
  }

}
public class parametersiconstructor {
  public static void main(String[] args) {
  cuboid c1=new cuboid(1000,20,30,777);
c1.display();

      
  }
}
