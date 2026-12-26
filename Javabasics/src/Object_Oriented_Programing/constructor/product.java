package Object_Oriented_Programing.constructor;
class Products{
private String itemno;
private String name;
private int price;
private int qty;
public Products(){
  itemno="d2312";
  name="T-Shirt";
  price =200;
  qty =15;
}
public int discount(int percent){
  if(percent >1 && percent<20){
    if(price>150){
      int discprice=(price*percent)/100;
      return price-discprice;
    }
  }
    return price;
  }
public void info(){
  System.out.println(itemno);
  System.out.println(name);
  System.out.println("regular price "+price);
  System.out.println("discounted price "+discount(7));
  System.out.println("qty avalible "+qty);
}
void setprice(int k){
  price=k;

}

}

public class product {
    public static void main(String args[]){
    Products n1=new Products();
    n1.info();
    n1.setprice(300);
    n1.info();
  }
  
}
