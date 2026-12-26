package basics.string;

public class regularexpression {
  public static void main(String args[]){
    String str1="a9";
    System.out.println(str1.matches("."));
     System.out.println(str1.matches("[abc]"));
       System.out.println(str1.matches("[a-z][0-9]"));
  }
}
