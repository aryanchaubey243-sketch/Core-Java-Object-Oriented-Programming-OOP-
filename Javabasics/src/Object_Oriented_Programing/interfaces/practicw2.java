package Object_Oriented_Programing.interfaces;
class phone{
  public void call(){
    System.out.println("made a call");
  }
   public void sms(){
    System.out.println("made a sms");
  }
}
interface icamera{
  public void click();
  public void record();
}
interface  musicplayr{
  public void start();
  public void stop();
  public void pause();
}
class smartphone extends phone implements icamera,musicplayr{
  public void videocall(){
     System.out.println("made a video call");
  }
  public void click(){
     System.out.println("khichik");
  }
   public void record(){
     System.out.println("khichik recording");
  }
   public void start(){
     System.out.println("start music");
  }
  public void stop(){
     System.out.println("stop music");
  }
  public void pause(){
     System.out.println("band music");
  }

}

public class practicw2 {
  public static void main(String[] args) {
    smartphone s=new smartphone();
    phone p=s;
    icamera c=s;
    musicplayr m=s;
    p.call();
    c.click();
      m.stop();
        s.call();
      s.click();
        s.stop();
    }
  
}
