package Object_Oriented_Programing.Multithreading.Synchronisation;
/* not synchronized */class Mydata{
 synchronized public void display(String str){
  // synchronized (this){ sync block 
    for(int i=0;i<str.length();i++){
      System.out.print(str.charAt(i));
    }
 // }
}
}
class Mythread1 extends Thread{
  Mydata d1;
public Mythread1(Mydata dat){
  d1=dat;
}
   
  public void run(){
    // try{       
    //     Thread.sleep(50);
    //    }
    //    catch (Exception e){
    //     System.out.println(e);
    //    }
    d1.display("Hello world ");
  }
}
class Mythread2 extends Thread{
  Mydata d2;
public Mythread2(Mydata dat){
  d2=dat;
}

  public void run(){
    d2.display("welcome");
  }
}
public class sync1 {
  public static void main(String[] args) {
      Mydata data=new Mydata();
      Mythread1 t1=new Mythread1(data);
        Mythread2 t2=new Mythread2(data);
        t1.start();
        t2.start();
     
  }
}
