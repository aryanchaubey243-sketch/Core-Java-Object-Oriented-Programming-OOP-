package basics.arrays;

public class rotateinset {
  public static void main(String args[]){
    int a[]= new int[16];
   a[0]=10;
      a[1]=11;
         a[2]=1;
            a[3]=2;
               a[4]=10;
      a[5]=11;
         a[6]=1;
            a[7]=2;
            a[8]=6;
    int temp=a[0];
    // for(int i=0;i<a.length-1;i++){  //rotation
    //   a[i]=a[i+1];
    // }
    a[a.length-1]=temp;
    // for(int i:a){
    //   System.out.print(i+" ");
    // }
    int insert=8;
    int pos=6;
    for(int i=a.length-1;i>pos;i--){
      a[i]=a[i-1];
    }
    a[pos]=insert;
     for(int i:a){
      System.out.print(i+" ");
    }
  }
}
