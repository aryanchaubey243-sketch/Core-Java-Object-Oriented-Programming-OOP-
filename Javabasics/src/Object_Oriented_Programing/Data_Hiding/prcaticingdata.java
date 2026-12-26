package Object_Oriented_Programing.Data_Hiding;
class rectangle{
  private int length;
  private int breadth;
  public int area(){
    return length*breadth;
  }
  public void setlength(int k){
    if(k>0)
    length=k;
  else length=0;
  }
  public void setbreadth(int k){
      if(k>0)
    breadth=k;
  else breadth=0;
  }
   public int getlength(){
    return length;
  }
 public int getbreadth(){
    return breadth;
  }
}
public class prcaticingdata {
  public static void main(String Args[]){
  rectangle r1=new rectangle();
  // r1.length=4;
  System.out.println(r1.getlength());
  r1.setlength(5);
  r1.setbreadth(5);
  System.out.println(r1.area());
  }
}
