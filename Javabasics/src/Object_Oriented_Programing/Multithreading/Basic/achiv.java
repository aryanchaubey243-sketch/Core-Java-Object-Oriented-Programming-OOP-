package Object_Oriented_Programing.Multithreading.Basic;
class trying extends Thread{
  public void run(){
    int i=1;
    while(i<5){
      System.out.println(i+"hello");
      i++;
    }
  }
}
public class achiv {
  public static void main(String[] args) {
      trying t= new trying();
      t.start();
      
      int i=1;
    while(i<5){
      System.out.println(i+"mhello");
      i++;
    }
  }
}
