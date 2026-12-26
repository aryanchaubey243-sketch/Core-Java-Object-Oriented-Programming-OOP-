package basics.method;

public class passobj {
  static void change(int a[],int index,int value){
    a[index]=value;
  }
  public static void main(String args[]){
   int a[]={2,4,6,8,10};
   change(a,2,10);
   for(int i:a){
    System.out.print(i+" ");
   }
  }
}
