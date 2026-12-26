package basics.startofjava;
import java.util.*;
public class areaoftrian {
  public static void main(String args[]){
    Scanner s=new Scanner (System.in);
    float S1,S2 ,S3;
    double area;
    System.out.print("Enter S1 ");
    S1=s.nextFloat();
      System.out.print("Enter S2 ");
    S2=s.nextFloat();
System.out.print("Enter S3 ");
    S3=s.nextFloat();
    float S=(S1+S2+S3)/2f;
    area=Math.sqrt(S*(S-S1)*(S-S2)*(S-S3));
    System.out.println("The Triangle with height "+S1+" base "+ S2+" and third side "+ S3+" has area= "+ area);
    s.close();
  }
  
}
