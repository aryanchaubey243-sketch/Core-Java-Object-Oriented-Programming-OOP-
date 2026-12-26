package basics.arrays;

public class secondlargest {
  public static void main(String args[]){
    int a[]={3,9,7,8,12,6,15,5,4,10,14};
    int sum=0;
    for(int i:a){     //sum
      sum=sum+i;
    }
    int target=5;
    boolean k=false;   // linear search
    for(int i:a){
      if(i==target){
        k=true;
        break;
      }
    }
    int max=a[0];   //max elemnt
    for(int i:a){
      if(i>max){
        max=i;
      }
    }
    int smax=a[0];//smax
    int maxi=a[0];
    for(int i:a){
      if(i>maxi){
        smax=maxi;
        maxi=i;
      }
      else if(i<maxi&&i>smax){
        smax=i;
      }
    }
    System.out.println("the sum is "+sum+" traget is found "+ k+" and max is "+max+" second max is "+ smax);

  }
}
