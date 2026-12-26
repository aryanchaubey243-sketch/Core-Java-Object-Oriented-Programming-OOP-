package basics.method;

public class varargsstudentcha {
  static void max(int ...x){
    int maxi=Integer.MIN_VALUE;
    int sum=0;
    for(int i:x){
      if(i>maxi) maxi=i;
      sum+=i;
    }
    System.out.println(maxi);
        System.out.println(sum);

  }
  static double max(double ...p){  //method overloding
    double sum=0;
    for(double i:p){
     sum+=i;
    }
   return sum;
  }
  public static void main(String ...args){
    max();
    max(10,20);
    max(2,4,5,6,7,8,9);
   System.out.println("Discount is " +max(2.5d,3.9d));
  }
}
