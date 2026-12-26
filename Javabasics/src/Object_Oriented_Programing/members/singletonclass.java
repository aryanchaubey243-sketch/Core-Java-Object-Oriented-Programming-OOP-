package Object_Oriented_Programing.members;
class coffeemachine{
  private int coffeqty;
  private int waterqty;
  public int y=10;
  static private coffeemachine cfy=null;
  private coffeemachine(){
    coffeqty=1;
    waterqty=10;
      }
      public int getcoffeqty(){
    return coffeqty;
      }
       public int getwatereqty(){
    return waterqty;
      }
    public static coffeemachine getinstance(){
      if(cfy==null){
        cfy=new coffeemachine();
      }
      return cfy;
    }
}
public class singletonclass {
  public static void main(String[] args) {
    coffeemachine c1=coffeemachine.getinstance();
   coffeemachine c2=coffeemachine.getinstance();
      System.out.println(c1.y);
      c2.y=50;
        System.out.println("same y change hua means same object"+c1.y);
      System.out.println(c1.y);
           System.out.println("you can only create single object"+c1.getcoffeqty());
       System.out.println(c1==c2);//same objs
  }
  
}
