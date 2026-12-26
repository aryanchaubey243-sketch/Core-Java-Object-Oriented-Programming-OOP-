package Object_Oriented_Programing.members;
class myi{
  static int y=10;
   static{
    System.out.println("hii i am statiic block 1 i can only access the satic members of a class");
    // int s=10;
  }
  static{
    System.out.println("hii i am statiic block 2 i can only access the satic members of a class");
  }
}
public class saticblock {
  // static{
  //   System.out.println("hii i am statiic block 1 i can only access the satic members of a class");
  //   // int s=10;
  // }
  // static{
  //   System.out.println("hii i am statiic block 2 i can only access the satic members of a class");
  // }
  public static void main(String[] args) {
     System.out.println(" hii i am main ");
    // myi m=new myi(); 
  }
      // static{
      //   System.out.println(" hii i am main static");
      // }
  
}
