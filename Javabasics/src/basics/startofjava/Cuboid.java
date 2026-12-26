package basics.startofjava;

import java.util.Scanner;

public class Cuboid {
    public static void main(String args[]){
      Scanner s=new Scanner(System.in);
      float len ,bre,hei;
     System.out.print("Enter length "); 
     len=s.nextFloat();
        System.out.print("Enter breadth "); 
     bre=s.nextFloat();
        System.out.print("Enter heih=ght "); 
     hei=s.nextFloat();
     float volume=len*hei*bre;
     float frontarea=len*hei;
     float rightarea=bre*hei;
     float bottarea=len*bre;
     float totalArea=2*(frontarea+rightarea+bottarea);
     System.out.println("Total surface area is "+totalArea+" the volume is "+volume);
     s.close();
      }
  
}
