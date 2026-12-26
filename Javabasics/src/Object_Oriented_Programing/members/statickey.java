package Object_Oriented_Programing.members;
class hondacity{
  static long price=10;
   int x=12,y;
  static double onroadprice(String city){
    
    switch(city){
      case "delhi":
        return (double) price+price*0.1;
        case "mumbai":
          return (double) price+price*0.2;
        
          default: return (double) price;
    }
  
  }

}

public class statickey {
  public static void main(String[] args) {
    //  System.out.println(hondacity.onroadprice("mumbai"));
    // hondacity h1=new hondacity();
    // hondacity h2=new hondacity();
    //   System.out.println(h1.price);
    //   System.out.println(h2.price);
    //  System.out.println ( h1.onroadprice("delhi"));
     System.out.println ( hondacity.onroadprice("mumbai"));
  }
  
}
