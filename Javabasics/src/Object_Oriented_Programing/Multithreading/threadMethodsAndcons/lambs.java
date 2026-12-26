package Object_Oriented_Programing.Multithreading.threadMethodsAndcons;
@FunctionalInterface
interface A{
int add(int a,int b);
}
public class lambs {
  public static void main(String[] args) {
 A obj=( a,b )-> a+b;
//  A obj1=new A() {
//   public int add(int a,int b){
//     return a+b; can have multiple statement
//   }
//  };
     int res= obj.add(2,3);
     System.out.println(res);
  }
}
