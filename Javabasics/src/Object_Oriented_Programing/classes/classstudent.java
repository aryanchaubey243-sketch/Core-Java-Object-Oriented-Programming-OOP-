package Object_Oriented_Programing.classes;
class student{
  public long roll;
  public String name;
  public String course;
  public int m1,m2,m3;
  public void details(){
    System.out.println("Name : "+name);
     System.out.println("roll no : "+roll);
     System.out.println("course : "+course);
  } 
   public int total(){
   return ( m1+m2+m3);
  }
  public float average(){
   return ( m1+m2+m3)/3;
  }



}

public class classstudent {
   public static void main(String args[]){
    student s1=new student();
    s1.m1=5;
    s1.m2=4;
    s1.m3=1;
    s1.name="Aryan";
    s1.roll=240160314;
    s1.course="B_Tech";
    s1.details();
      System.out.println("tota : "+s1.total());
        System.out.println("average  : "+s1.average());
   }
}
