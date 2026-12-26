package basics.arrays;

public class arraysbasic {
  public static void main(String args[]){
    int a[]=new int [5];
   
    a[1]=3;
    for(int i=0;i<a.length;i++)   //for loop 
       System.out.print(a[i]+" ");
    for(int i:a)  //for each 
      System.out.print(i+" ");

  }
}
