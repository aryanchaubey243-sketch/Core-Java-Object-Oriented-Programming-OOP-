package Object_Oriented_Programing.ExceptionHandeling.studentchal;
class underFlowException extends Exception{
  public String toString(){
   return "stack Underflow";
  }
}
class overFlowException extends Exception{
  public String toString(){
   return "stack overflow";
  }
}
class stack{
  private int size;
  private int[] stackk;
  private int top=-1;
  public stack(int sz){
    size=sz;
   stackk=new int[size];
  }
  public void push(int x) throws overFlowException{
    if(top==size-1){
  throw new overFlowException();
    }
    top++;
    stackk[top]=x;
    
  }
  public int pop() throws underFlowException{
    if(top==-1){
  throw new underFlowException();
    }
        return stackk[top--];
  }

}
public class challenge {
  public static void main(String[] args) {
      stack s1=new stack(4);
      
    try{ 
      s1.push(5);
     }
     catch(overFlowException e){
   System.out.println(e);
     }
       try{ 
      System.out.println(s1.pop());
     }
     catch(underFlowException e){
   System.out.println(e);
     }
  }

}
