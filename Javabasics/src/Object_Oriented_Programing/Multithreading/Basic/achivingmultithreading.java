package Object_Oriented_Programing.Multithreading.Basic;
/*
using seprate class for extending thread
class Mythread extends Thread{
  public void run(){
    int i=1;
    while(i<6){
      System.out.println(i+"hello");
      i++;
    }
  }
}
public class achivingmultithreading {
  public static void main(String[] args) {
      Mythread m=new Mythread();
      m.run();
        int i=1;
    while(i<6){
      System.out.println(i+"world");
      i++;
    }
  }
}

using same class for extending thread
*/
public class achivingmultithreading extends Thread {
public void run(){
    int i=1;
    while(i<6){
      System.out.println(i+"hello");
      i++;
    }
  }
   public static void main(String[] args) {
      achivingmultithreading m=new achivingmultithreading();
      m.start();
        int i=1;
    while(i<6){
      System.out.println(i+"world");
      i++;
    }
  }
}
