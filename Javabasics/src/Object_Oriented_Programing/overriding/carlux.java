package Object_Oriented_Programing.overriding;
class car{
public void start () {System.out.println("car started");}
public void accelerate () {System.out.println("car acce");}
public void changegear () {System.out.println("car change gear");}

}
class luxarycar extends car{
@Override
public void changegear () {System.out.println("car automatic change gear");}
public void openroof(){
  System.out.println("roof open");
}

}


public class carlux {
  public static void main(String[] args) {
      car c=new luxarycar();
      c.start();
      c.accelerate();
      c.changegear();
     // c.openroof(); opencar not present in super hence nort caled
  }
  
}
