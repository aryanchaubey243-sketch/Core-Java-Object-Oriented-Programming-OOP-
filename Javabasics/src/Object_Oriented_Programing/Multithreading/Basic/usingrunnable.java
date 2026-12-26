package Object_Oriented_Programing.Multithreading.Basic;
/* using seprate class for runnable


class my implements Runnable{
public void run(){
  int i=1;
  while(i<6){
    System.out.println(i+"hello");
    i++;
  }
}
}
public class usingrunnable {
  public static void main(String[] args) {
      my m=new my();
      Thread t=new Thread(m);
      t.start();
      int i=1;
    while(i<6){
      System.out.println(i+"world");
      i++;
    }
  }
  
}

using one class fopr runnable
*/
public class usingrunnable implements Runnable{
 public  void run(){
  int i=1;
  while(i<6){
    System.out.println(i+"hello");
    i++;
  }
 }
 public static void main(String[] args) {
         usingrunnable m=new usingrunnable();
      Thread t=new Thread(m);
      t.start();
      int i=1;
    while(i<6){
      System.out.println(i+"world");
      i++;
    }
 }

}

