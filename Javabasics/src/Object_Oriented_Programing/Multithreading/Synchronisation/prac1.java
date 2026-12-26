package Object_Oriented_Programing.Multithreading.Synchronisation;
class Atm{

 synchronized  public void withdraw(){
      
   System.out.println("withdraw is succesful by "+Thread.currentThread().getName());
  }
synchronized public void deposit(){
    
      System.out.println("deposit is succesful by "+Thread.currentThread().getName());  
    
  }
}
class user1 extends Thread{
Atm a1;
public user1(Atm a1,String name){
  super(name);
  this.a1=a1;
}

public void run(){
  synchronized(a1){
  a1.deposit();
  a1.withdraw();
}
}
}
class user2 extends Thread{
Atm a1;
public user2(Atm a1,String name){
   super(name);
  this.a1=a1;
}
public void run(){
  synchronized(a1){
  a1.deposit();
  a1.withdraw();
}
}
}
class user3 extends Thread{
Atm a1;
public user3(Atm a1,String name){
   super(name);
  this.a1=a1;
}
public void run(){
  synchronized(a1){
  a1.deposit();
  a1.withdraw();
}
}
}
public class prac1 {
  public static void main(String[] args) {
      Atm a1= new Atm();
      user1 t1=new user1(a1,"user1");
        user2 t2=new user2(a1,"user2");
          user3 t3=new user3(a1,"user3");
          t1.start();
            t2.start();
            t3.start();


  }
}
