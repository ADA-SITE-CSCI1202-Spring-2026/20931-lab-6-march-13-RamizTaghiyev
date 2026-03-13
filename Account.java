 //i did this 2 tasks in 1 single file to prep for midterm 
// i hope its ok

public class Account {
    
    public static void main(String[] args){
        
        //tests 
        
        Account myAccount = new Account(12345, "Ramiz", 100.0);
        
        try {
            myAccount.withdraw(500.0); 
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private int accountNumber;
    private String accountHolderName;
    double balance;

    Account(int accountNumber, String accountHolderName, double balance){
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance; 
    }
    
    public int getAccountNumber(){
        return this.accountNumber;
    }
    
    public void setAccountNumber(int newAccountNumber){
        this.accountNumber = newAccountNumber;
    }    
    
    //other
    public String getAccountHolderName(){
        return this.accountHolderName;
    }
    
    public void setAccountHolderName(String newAccountHolderName){
        this.accountHolderName = newAccountHolderName;
    }   
    
    public void deposit(double amount){
        this.balance+=amount;
    }
    
    public void withdraw(double amount){
        if (amount > this.balance) {
            throw new InvalidAmountException("NOOOOOOOOOOOOOOOOOO1!!!11");
        }
        this.balance -= amount;
    }
}

class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
}