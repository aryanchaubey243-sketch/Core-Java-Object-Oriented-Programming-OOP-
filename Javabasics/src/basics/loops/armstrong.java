package basics.loops;

public class armstrong {
  public static void main(String args[]){
    int n=128;
    int dig=0;
    int k=n;
    int rev=0;
    while(k!=0){
      k=k/10;
      dig++;
    }
    k=n;
    int sum=0;
     while(k!=0){
      int a=k%10;
      rev=rev*10+a;
      System.out.print(a);
      sum+=Math.unsignedPowExact(a, dig);
      k=k/10;
     
    }
    System.out.println();
    System.out.println(dig);
    System.out.println(rev);
    if(sum==dig) System.out.println("Yes ARMSTRONG");
    else System.out.println("NO ARMSTRONG");
        if(rev==dig) System.out.println("Yes palindrome");
    else System.out.println("NO palindrome");
  }
}
