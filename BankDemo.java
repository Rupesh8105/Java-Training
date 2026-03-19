class BankAccount { 
 
    private double balance; 
 
    public void deposit(double amount) { 
        if(amount > 0) 
            balance += amount; 
    } 
 
    public void withdraw(double amount) { 
        if(amount <= balance) 
            balance -= amount; 
        else 
            System.out.println("Insufficient Balance"); 
    } 
 
    public double getBalance() { 
        return balance; 
    } 
} 
 
public class BankDemo { 
public static void main(String[] args) { 
BankAccount acc = new BankAccount(); 
acc.deposit(10000); 
acc.withdraw(3000); 
System.out.println("Remaining Balance: " + acc.getBalance()); 
} 
} 