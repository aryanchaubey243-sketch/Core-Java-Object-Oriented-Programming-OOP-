package company.hr.maining;
import company.hr.emoloyee.emoloyee;
import company.hr.hrtest.hrtes;
public class torun {
  public static void main(String[] args) {
      hrtes h=new hrtes();
      emoloyee em=new emoloyee();
      System.out.println(" called from torun only public method are beieng called from this main because it is inside seprate package");
      h.displayName();
      // System.out.println(em.age); default not visible
      // System.out.println(em.name); not visible since protected and it is not a sub class
      System.out.println("hii i am public  called from torun "+em.id);
      System.out.println("hii i am public salary getter methodn called from torun "+em.getSalary());
  }
  
}
