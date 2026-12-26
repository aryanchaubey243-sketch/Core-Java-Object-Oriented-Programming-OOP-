package Object_Oriented_Programing.Multithreading.threadMethodsAndcons;
class mythread1 extends Thread{
  public mythread1(String name){
    super(name);
  
  }
  public void run(){
    int i=1;
    while(true){
      System.out.println(i+"hii");
      i++;
      try{
      Thread.sleep(1000);
      }
      catch(Exception e){
        System.out.println(e);
      }
    }
  }
}
public class workingrevision {
  public static void main(String[] args) throws Exception {
      mythread1 t1=new mythread1("My thread name1");
    t1.start();
    t1.interrupt();
      // System.out.println( "id "+t1.threadId());      
      //  System.out.println("name "+ t1.getName());       
      //   System.out.println( "priority "+t1.getPriority());
         
      //    System.out.println("state "+t1.getState());
      // System.out.println("Alive "+t1.isAlive());
  }
}
