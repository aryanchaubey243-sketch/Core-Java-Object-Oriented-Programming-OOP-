package Object_Oriented_Programing.Multithreading.Synchronisation;
class Mydata1{
  int value=0;
  boolean flag=true;

  synchronized public void set(int v){
   while(flag!=true){ 
    try {
      wait();
    }
    catch (Exception e) {System.out.println(e);}

  }
  flag=false;
    value=v;
     System.out.println("producer "+value);
    notify();
  }

    synchronized public int get(){
     int x=0;
     while(flag!=false){ 
    try {
      wait();
    }
    catch (Exception e) {System.out.println(e);}

  }
    x=value;
     System.out.println("consumer "+x);
    flag=true;
    notify();
    return x;
  }

}
class producer extends Thread{
  Mydata1 d1;
  public producer(Mydata1 d){
    d1=d;
  }
  public void run(){
    int i=1;
    while(i<11){
      d1.set(i);
     // System.out.println("producer "+i);
      i++;
    }
  }
}
class consumer extends Thread{
  Mydata1 d1;
  public consumer(Mydata1 d){
    d1=d;
  }
  public void run(){
    int i=1;
    while(i<11){
      d1.get();
    //  System.out.println("consumer "+j);
      i++;
    }
  }
}
public class ipc {
  public static void main(String[] args) {
    Mydata1 d=new Mydata1();
    producer p1=new producer(d);
    consumer p2=new consumer(d);
    p1.start();
    p2.start();
    
  }
  
}
