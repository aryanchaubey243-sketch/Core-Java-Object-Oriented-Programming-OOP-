package basics.method;

public class varargs {
  // static void show(int y,int ...x){
  // for(int i:x){  System.out.println(i);}
  // }
  static void show(int start,String ...x){
 for(int i=0;i<x.length;i++){System .out.println((start++)+". "+x[i]);start++;}
  }
  public static void main(String args[]){
//     show(2);
//  show(10);
//  show(10,20 ,30);
//  show(2,new int[]{3,5,6,7});
     show(5,"aryan ","chaubey","ram");
  }
}
