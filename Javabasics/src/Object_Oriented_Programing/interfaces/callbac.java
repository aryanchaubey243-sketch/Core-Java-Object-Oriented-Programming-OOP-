package Object_Oriented_Programing.interfaces;
interface member{
  public void callback();
  public static void d(){
    System.out.print("hii");
  }
}
class store{
  member[] mem=new member[100];
  int count=0;
  public void register(member m){
    mem[count++]=m;
  }
  public void invitForSale(){
    for(int i=0;i<count;i++){
      //System.out.println();
      mem[i].callback();
    }
  }
}
class customer implements member{
  String name;
  public customer(String name){
    this.name=name;
  }
  public void callback(){
    System.out.println(name+" ok i will visit");
  }
}
public class callbac {
  public static void main(String[] args) {
    store s=new store();
    customer c1=new customer("Aryan");
     customer c2=new customer("suunny");
      s.register(c1);
      s.register(c2);
      s.invitForSale();
      
  }
  
}
