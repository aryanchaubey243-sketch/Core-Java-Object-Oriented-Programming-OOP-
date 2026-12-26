package basics.method;
import java .util.*;
public class max {
  static void maxi(int a[]){
    int max=a[0];   //max elemnt
    for(int i:a){
      if(i>max){
        max=i;
      }
    }
    System.out.print(max);
  }
  public static void main(String args[]){
 Scanner s=new Scanner(System .in);
 int n=s.nextInt();
 int[] arr=new int[n];
 for(int i=0;i<n;i++){
  arr[i]=s.nextInt();
 }
maxi(arr);
 s.close();
 }
  
}
