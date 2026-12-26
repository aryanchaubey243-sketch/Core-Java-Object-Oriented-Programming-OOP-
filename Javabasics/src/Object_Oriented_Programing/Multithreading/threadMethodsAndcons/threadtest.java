package Object_Oriented_Programing.Multithreading.threadMethodsAndcons;
class mythread extends Thread{
  public mythread(String name){
    super(name);
    // setPriority(MAX_PRIORITY);
  }
  public void run(){
    int count=1;
    while(true){
      System.out.println(count++);
     try{
       Thread.sleep(1000);
     } 
     catch(Exception e){
      System.out.println(e);
     }
    }
  }
}
public class threadtest {
  public static void main(String[] args)throws Exception {

      mythread t=new mythread("My name 1");
      t.start();
      t.interrupt();
     // t.setPriority(10);

    //  System.out.println( t.threadId());
    //  System.out.println(t.getName());
    //   System.out.println(t.getPriority());
    //    t.start();
    // System.out.println(t.getState());
    //   System.out.println(t.isAlive());
  }
}
