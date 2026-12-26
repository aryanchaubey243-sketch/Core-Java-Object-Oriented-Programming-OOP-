package Object_Oriented_Programing.ExceptionHandeling.throwandthrows;
class MinBalanceException extends Exception{
  public String toString(){
    return " Balance cannot go below 5000 ";
  }
}
class IllegalBalanceException extends Exception{
  public String toString(){
    return " amount to be deposited cannot  be negative";
  }
}
class AccountCannotbeopenException extends Exception{
   public String toString(){
    return " To open account you must have 5k ";
  }
}
class Account{
  private int balance=0;
  public Account(int balance) throws AccountCannotbeopenException{
    if(balance<5000) {
      throw new AccountCannotbeopenException();
    }
    this.balance=balance;
  }
  public int getBalance(){
    return balance;
  }
  public void deposit(int amount) throws IllegalBalanceException{   
     if(amount>0){
      this.balance+=amount;
      System.out.println("Your "+amount+" credited to you account and ur new balance is "+(this.balance));
    }
    else {
      throw new IllegalBalanceException();
    }  
  }
  public void withdraw(int amount) throws MinBalanceException{
    if(balance-amount<5000){
      throw new MinBalanceException();
    }
   balance= balance-amount;
  System.out.println("Your "+amount+" debited yor new balance is "+(balance));
  }
}
public class practicinexception {
  public static void main(String[] args) {
      try{
        Account a=new Account(5000);
        System.out.println("Your current Balance is "+a.getBalance());
        try{
          a.deposit(500);
          a.withdraw(2);
        }
        catch(IllegalBalanceException e){
          System.out.println(e);
        }
        
        catch(MinBalanceException e){
          System.out.println(e);
        }
      }
      catch(AccountCannotbeopenException e){
          System.out.println(e);
      }
  }
}
