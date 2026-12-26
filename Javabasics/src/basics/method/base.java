package basics.method;

public class base {
  static int max(int x,int y){
    if(x>=y) return x;
    return y;
  }
  public static void main(String args[]){
   int a=10;
   int b=15;
   int c=max(a,b); 
   System.out.println(c);
  }
}
