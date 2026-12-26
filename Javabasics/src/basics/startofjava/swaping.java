package basics.startofjava;

public class swaping {
  public static void main(String args[]){
   byte a=9,b=12;
   byte c=0;
 c=(byte)(a|c);
 c=(byte)(c<<4);
  c=(byte)(c|b);
    System.out.println((c&0b00001111));
     System.out.println((c&0b00001111>>4));
  }
  
}
