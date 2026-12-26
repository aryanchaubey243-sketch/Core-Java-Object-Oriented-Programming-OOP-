package Object_Oriented_Programing.Multithreading.threadMethodsAndcons;
class mythreads extends Thread{
 
  public void run(){
    int count=1;
    while(true){
      System.out.println(count++ +"hii");
   
    }
  }
}
public class moremul {
  public static void main(String[] args)throws Exception {
       mythreads t1=new mythreads();
       t1.setDaemon(true);
       t1.start();
      //  try{
      //   Thread.sleep(10);
      //  }
      //  catch(Exception e){
      //   System.out.println(e);
      //  }
      // Thread mainthread=Thread.currentThread();
      // mainthread.join(10);
       int count=1;
    while(true){
      System.out.println(count++ +"hii main");
     // Thread.yield();
   
    }
  
  }
}
